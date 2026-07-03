package com.svsacademy.controller;

import com.svsacademy.dto.AuthResponse;
import com.svsacademy.dto.LoginRequest;
import com.svsacademy.dto.SignupRequest;
import com.svsacademy.service.AdminAuthService;
import com.svsacademy.service.StudentService;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/auth")
public class AuthController {

    private final StudentService studentService;
    private final AdminAuthService adminAuthService;

    public AuthController(StudentService studentService, AdminAuthService adminAuthService) {
        this.studentService = studentService;
        this.adminAuthService = adminAuthService;
    }

    /** Student sign up - mirrors the old signup.html Firebase createUserWithEmailAndPassword flow. */
    @PostMapping("/signup")
    public AuthResponse signup(@Valid @RequestBody SignupRequest request) {
        return studentService.signup(request);
    }

    /** Student login - records the attempt in login_history regardless of outcome. */
    @PostMapping("/login")
    public AuthResponse login(@Valid @RequestBody LoginRequest request, HttpServletRequest httpRequest) {
        return studentService.login(request, httpRequest);
    }

    /** Admin login - separate endpoint/table from students, matches old ADMIN_EMAILS concept. */
    @PostMapping("/admin-login")
    public AuthResponse adminLogin(@Valid @RequestBody LoginRequest request) {
        return adminAuthService.login(request);
    }
}
