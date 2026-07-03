package com.svsacademy.controller;

import com.svsacademy.dto.InquiryRequest;
import com.svsacademy.model.Inquiry;
import com.svsacademy.service.ContentService;
import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

/** Anyone (not logged in) can submit the contact form, same as the old Firestore rule "allow create: if true". */
@RestController
@RequestMapping("/api/public")
public class PublicController {

    private final ContentService contentService;

    public PublicController(ContentService contentService) {
        this.contentService = contentService;
    }

    @PostMapping("/inquiries")
    public Inquiry submitInquiry(@Valid @RequestBody InquiryRequest request) {
        return contentService.addInquiry(request);
    }
}
