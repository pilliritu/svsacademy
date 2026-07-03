package com.svsacademy.controller;

import com.svsacademy.dto.*;
import com.svsacademy.model.*;
import com.svsacademy.service.ContentService;
import com.svsacademy.service.StudentService;
import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/admin")
public class AdminController {

    private final StudentService studentService;
    private final ContentService contentService;

    public AdminController(StudentService studentService, ContentService contentService) {
        this.studentService = studentService;
        this.contentService = contentService;
    }

    // -----------------------------------------------------------------
    // STUDENTS + LOGIN VISIBILITY  <-- what you specifically asked for
    // -----------------------------------------------------------------

    /** Every student, with their last-login time/IP and total successful login count. */
    @GetMapping("/students")
    public List<StudentAdminView> getStudents() {
        return studentService.getAllStudentsWithLoginInfo();
    }

    @DeleteMapping("/students/{id}")
    public void deleteStudent(@PathVariable Long id) {
        studentService.deleteStudent(id);
    }

    /** Full login history (success + failed attempts) for one specific student. */
    @GetMapping("/students/{id}/logins")
    public List<LoginHistoryView> getStudentLogins(@PathVariable Long id) {
        return studentService.getLoginHistoryForStudent(id);
    }

    /** Every login attempt across the whole site, most recent first - "who has logged in". */
    @GetMapping("/logins")
    public List<LoginHistoryView> getAllLogins() {
        return studentService.getAllLoginHistory();
    }

    // -----------------------------------------------------------------
    // Teachers
    // -----------------------------------------------------------------
    @GetMapping("/teachers")
    public List<Teacher> getTeachers() {
        return contentService.getTeachers();
    }

    @PostMapping("/teachers")
    public Teacher addTeacher(@Valid @RequestBody TeacherRequest request) {
        return contentService.addTeacher(request);
    }

    @DeleteMapping("/teachers/{id}")
    public void deleteTeacher(@PathVariable Long id) {
        contentService.deleteTeacher(id);
    }

    // -----------------------------------------------------------------
    // Live classes
    // -----------------------------------------------------------------
    @GetMapping("/live-classes")
    public List<LiveClass> getLiveClasses() {
        return contentService.getLiveClasses();
    }

    @PostMapping("/live-classes")
    public LiveClass addLiveClass(@Valid @RequestBody LiveClassRequest request) {
        return contentService.addLiveClass(request);
    }

    @DeleteMapping("/live-classes/{id}")
    public void deleteLiveClass(@PathVariable Long id) {
        contentService.deleteLiveClass(id);
    }

    // -----------------------------------------------------------------
    // Recordings
    // -----------------------------------------------------------------
    @GetMapping("/recordings")
    public List<Recording> getRecordings() {
        return contentService.getRecordings();
    }

    @PostMapping("/recordings")
    public Recording addRecording(@Valid @RequestBody RecordingRequest request) {
        return contentService.addRecording(request);
    }

    @DeleteMapping("/recordings/{id}")
    public void deleteRecording(@PathVariable Long id) {
        contentService.deleteRecording(id);
    }

    // -----------------------------------------------------------------
    // Inquiries
    // -----------------------------------------------------------------
    @GetMapping("/inquiries")
    public List<Inquiry> getInquiries() {
        return contentService.getInquiries();
    }

    @PutMapping("/inquiries/{id}/contacted")
    public Inquiry markContacted(@PathVariable Long id) {
        return contentService.markContacted(id);
    }

    @DeleteMapping("/inquiries/{id}")
    public void deleteInquiry(@PathVariable Long id) {
        contentService.deleteInquiry(id);
    }

    // -----------------------------------------------------------------
    // Dashboard stats
    // -----------------------------------------------------------------
    @GetMapping("/stats")
    public Map<String, Integer> getStats() {
        return Map.of(
                "students", studentService.getAllStudentsWithLoginInfo().size(),
                "teachers", contentService.getTeachers().size(),
                "inquiries", contentService.getInquiries().size(),
                "liveClasses", contentService.getLiveClasses().size()
        );
    }
}
