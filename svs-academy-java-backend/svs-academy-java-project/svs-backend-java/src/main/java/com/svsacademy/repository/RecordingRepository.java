package com.svsacademy.repository;

import com.svsacademy.model.Recording;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface RecordingRepository extends JpaRepository<Recording, Long> {
    List<Recording> findAllByOrderByDateDesc();
}
