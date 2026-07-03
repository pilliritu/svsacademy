package com.svsacademy.service;

import com.svsacademy.dto.*;
import com.svsacademy.model.*;
import com.svsacademy.repository.*;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ContentService {

    private final TeacherRepository teacherRepository;
    private final LiveClassRepository liveClassRepository;
    private final RecordingRepository recordingRepository;
    private final InquiryRepository inquiryRepository;

    public ContentService(TeacherRepository teacherRepository,
                           LiveClassRepository liveClassRepository,
                           RecordingRepository recordingRepository,
                           InquiryRepository inquiryRepository) {
        this.teacherRepository = teacherRepository;
        this.liveClassRepository = liveClassRepository;
        this.recordingRepository = recordingRepository;
        this.inquiryRepository = inquiryRepository;
    }

    // ---- Teachers ----
    public Teacher addTeacher(TeacherRequest req) {
        Teacher t = new Teacher();
        t.setName(req.getName());
        t.setQualification(req.getQualification());
        return teacherRepository.save(t);
    }

    public List<Teacher> getTeachers() {
        return teacherRepository.findAll();
    }

    public void deleteTeacher(Long id) {
        teacherRepository.deleteById(id);
    }

    // ---- Live classes ----
    public LiveClass addLiveClass(LiveClassRequest req) {
        LiveClass lc = new LiveClass();
        lc.setSubject(req.getSubject());
        lc.setDate(req.getDate());
        lc.setTime(req.getTime());
        lc.setLink(req.getLink());
        return liveClassRepository.save(lc);
    }

    public List<LiveClass> getLiveClasses() {
        return liveClassRepository.findAllByOrderByDateAsc();
    }

    public void deleteLiveClass(Long id) {
        liveClassRepository.deleteById(id);
    }

    // ---- Recordings ----
    public Recording addRecording(RecordingRequest req) {
        Recording r = new Recording();
        r.setSubject(req.getSubject());
        r.setTitle(req.getTitle());
        r.setDate(req.getDate());
        r.setLink(req.getLink());
        return recordingRepository.save(r);
    }

    public List<Recording> getRecordings() {
        return recordingRepository.findAllByOrderByDateDesc();
    }

    public void deleteRecording(Long id) {
        recordingRepository.deleteById(id);
    }

    // ---- Inquiries ----
    public Inquiry addInquiry(InquiryRequest req) {
        Inquiry i = new Inquiry();
        i.setName(req.getName());
        i.setPhone(req.getPhone());
        i.setCourse(req.getCourse());
        return inquiryRepository.save(i);
    }

    public List<Inquiry> getInquiries() {
        return inquiryRepository.findAllByOrderByCreatedAtDesc();
    }

    public Inquiry markContacted(Long id) {
        Inquiry i = inquiryRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Inquiry not found"));
        i.setStatus("Contacted");
        return inquiryRepository.save(i);
    }

    public void deleteInquiry(Long id) {
        inquiryRepository.deleteById(id);
    }
}
