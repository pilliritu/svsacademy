package com.svsacademy.service;

import com.svsacademy.config.JwtUtil;
import com.svsacademy.dto.*;
import com.svsacademy.model.LoginHistory;
import com.svsacademy.model.Student;
import com.svsacademy.repository.LoginHistoryRepository;
import com.svsacademy.repository.StudentRepository;
import jakarta.servlet.http.HttpServletRequest;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
public class StudentService {

    private final StudentRepository studentRepository;
    private final LoginHistoryRepository loginHistoryRepository;
    private final PasswordEncoder passwordEncoder;
    private final JwtUtil jwtUtil;

    public StudentService(StudentRepository studentRepository,
                           LoginHistoryRepository loginHistoryRepository,
                           PasswordEncoder passwordEncoder,
                           JwtUtil jwtUtil) {
        this.studentRepository = studentRepository;
        this.loginHistoryRepository = loginHistoryRepository;
        this.passwordEncoder = passwordEncoder;
        this.jwtUtil = jwtUtil;
    }

    public AuthResponse signup(SignupRequest req) {
        if (studentRepository.existsByEmail(req.getEmail())) {
            throw new IllegalArgumentException("This email is already registered. Please login instead.");
        }
        Student s = new Student();
        s.setFirstName(req.getFirstName());
        s.setLastName(req.getLastName());
        s.setPhone(req.getPhone());
        s.setEmail(req.getEmail());
        s.setStudentClass(req.getStudentClass());
        s.setMode(req.getMode());
        s.setPassword(passwordEncoder.encode(req.getPassword()));
        studentRepository.save(s);

        String token = jwtUtil.generateToken(s.getEmail(), "STUDENT");
        return new AuthResponse(token, s.getFullName(), s.getEmail(), "STUDENT");
    }

    /**
     * Validates credentials AND records the attempt in login_history,
     * whether it succeeds or fails, so the admin can see everything.
     */
    @Transactional
    public AuthResponse login(LoginRequest req, HttpServletRequest httpRequest) {
        Student student = studentRepository.findByEmail(req.getEmail()).orElse(null);

        boolean success = student != null && passwordEncoder.matches(req.getPassword(), student.getPassword());

        LoginHistory history = new LoginHistory();
        history.setStudent(student); // may be null if email not found
        history.setEmailAttempted(req.getEmail());
        history.setIpAddress(extractIp(httpRequest));
        history.setUserAgent(httpRequest.getHeader("User-Agent"));
        history.setSuccess(success);
        loginHistoryRepository.save(history);

        if (!success) {
            throw new IllegalArgumentException("Invalid email or password.");
        }

        String token = jwtUtil.generateToken(student.getEmail(), "STUDENT");
        return new AuthResponse(token, student.getFullName(), student.getEmail(), "STUDENT");
    }

    private String extractIp(HttpServletRequest request) {
        String forwarded = request.getHeader("X-Forwarded-For");
        if (forwarded != null && !forwarded.isBlank()) {
            return forwarded.split(",")[0].trim();
        }
        return request.getRemoteAddr();
    }

    // ------------------------------------------------------------------
    // Admin-facing views
    // ------------------------------------------------------------------

    public List<StudentAdminView> getAllStudentsWithLoginInfo() {
        return studentRepository.findAll().stream().map(this::toAdminView).toList();
    }

    private StudentAdminView toAdminView(Student s) {
        long totalLogins = loginHistoryRepository.countByStudentAndSuccessTrue(s);
        LoginHistory last = loginHistoryRepository
                .findFirstByStudentAndSuccessTrueOrderByLoginTimeDesc(s).orElse(null);

        return new StudentAdminView(
                s.getId(),
                s.getFullName(),
                s.getEmail(),
                s.getPhone(),
                s.getStudentClass(),
                s.getMode(),
                s.getStatus(),
                s.getCreatedAt(),
                last != null ? last.getLoginTime() : null,
                last != null ? last.getIpAddress() : null,
                totalLogins
        );
    }

    public List<LoginHistoryView> getLoginHistoryForStudent(Long studentId) {
        Student s = studentRepository.findById(studentId)
                .orElseThrow(() -> new IllegalArgumentException("Student not found"));
        return loginHistoryRepository.findByStudentOrderByLoginTimeDesc(s).stream()
                .map(h -> new LoginHistoryView(
                        h.getId(), s.getFullName(), s.getEmail(),
                        h.getLoginTime(), h.getIpAddress(), h.getUserAgent(), h.isSuccess()))
                .toList();
    }

    /** All login attempts across every student, most recent first - "who has logged in to the site". */
    public List<LoginHistoryView> getAllLoginHistory() {
        return loginHistoryRepository.findAllByOrderByLoginTimeDesc().stream()
                .map(h -> new LoginHistoryView(
                        h.getId(),
                        h.getStudent() != null ? h.getStudent().getFullName() : "(unknown)",
                        h.getEmailAttempted(),
                        h.getLoginTime(), h.getIpAddress(), h.getUserAgent(), h.isSuccess()))
                .toList();
    }

    public void deleteStudent(Long id) {
        studentRepository.deleteById(id);
    }
}
