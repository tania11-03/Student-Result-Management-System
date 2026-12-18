package com.studentresult.student_result_management.repository;

import com.studentresult.student_result_management.entity.Result;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface ResultRepository extends JpaRepository<Result,Long> {
    List<Result> findByStudent_Id(Long studentId);

    boolean existsByStudent_IdAndSubject_SubjectId(Long studentId, Long subjectId);
    List<Result> findByStudent_IdAndPublishedTrue(Long studentId);
}
