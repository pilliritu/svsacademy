package com.svsacademy.repository;

import com.svsacademy.model.LoginHistory;
import com.svsacademy.model.Student;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface LoginHistoryRepository extends JpaRepository<LoginHistory, Long> {

    List<LoginHistory> findAllByOrderByLoginTimeDesc();

    List<LoginHistory> findByStudentOrderByLoginTimeDesc(Student student);

    long countByStudentAndSuccessTrue(Student student);

    Optional<LoginHistory> findFirstByStudentAndSuccessTrueOrderByLoginTimeDesc(Student student);
}
