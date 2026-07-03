package com.svsacademy.controller;

import com.svsacademy.model.LiveClass;
import com.svsacademy.model.Recording;
import com.svsacademy.service.ContentService;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

/** Endpoints the logged-in student dashboard (login.html) calls. */
@RestController
@RequestMapping("/api/student")
public class StudentController {

    private final ContentService contentService;

    public StudentController(ContentService contentService) {
        this.contentService = contentService;
    }

    @GetMapping("/live-classes")
    public List<LiveClass> liveClasses() {
        return contentService.getLiveClasses();
    }

    @GetMapping("/recordings")
    public List<Recording> recordings() {
        return contentService.getRecordings();
    }
}
