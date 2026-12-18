package com.studentresult.student_result_management.repository;

import com.studentresult.student_result_management.entity.Student;
import com.studentresult.student_result_management.entity.Subject;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface SubjectRepository extends JpaRepository<Subject,Long> {
    List<Subject> findByTeacherId(Long teacherId);
    List<Subject> findByTeacher_UserName(String userName);
}
