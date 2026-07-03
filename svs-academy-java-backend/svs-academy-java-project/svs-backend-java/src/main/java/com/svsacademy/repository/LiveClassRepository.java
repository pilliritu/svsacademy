package com.svsacademy.repository;

import com.svsacademy.model.LiveClass;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface LiveClassRepository extends JpaRepository<LiveClass, Long> {
    List<LiveClass> findAllByOrderByDateAsc();
}
