package com.studentresult.student_result_management.controller;

import com.studentresult.student_result_management.entity.Subject;
import com.studentresult.student_result_management.service.SubjectService;
import jakarta.validation.Valid;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/subjects")
public class SubjectController {
    private final SubjectService subjectService;
    public SubjectController(SubjectService subjectService){
        this.subjectService=subjectService;
    }
    @PostMapping
    public Subject addSubject(@Valid @RequestBody Subject subject){
        return subjectService.addSubject(subject);
    }
    @GetMapping
    public List<Subject> getAllSubject(){
        return subjectService.getAllSubjects();
    }
    @GetMapping("/{id}")
    public Subject getSubjectById(@PathVariable("id") Long subjectId) {
        return subjectService.getSubjectById(subjectId);
    }
    @DeleteMapping("/{id}")
    public String deleteSubject(@PathVariable("id") Long subjectId) {
        subjectService.deleteSubject(subjectId);
        return "Subject deleted successfully";
    }
    @PutMapping("/{id}")
    public Subject updateSubject(@Valid @PathVariable("id") Long subjectId,
                                 @RequestBody Subject subject) {
        return subjectService.updateSubject(subjectId, subject);
    }
    @PutMapping("/{subjectId}/assign-teacher/{teacherId}")
    public Subject assignTeacher(
            @PathVariable Long subjectId,
            @PathVariable Long teacherId) {

        return subjectService.assignTeacher(subjectId, teacherId);
    }
    @GetMapping("/my-subjects")
    public List<Subject> getMySubjects() {
        Authentication authentication =
                SecurityContextHolder.getContext().getAuthentication();

        String username = authentication.getName();

        return subjectService.getMySubjects(username);
    }
}
