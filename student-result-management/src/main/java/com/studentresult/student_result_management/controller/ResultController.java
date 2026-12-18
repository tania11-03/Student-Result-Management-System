package com.studentresult.student_result_management.controller;

import com.studentresult.student_result_management.DTO.StudentReportDTO;
import com.studentresult.student_result_management.entity.Result;
import com.studentresult.student_result_management.service.ResultService;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/results")
public class ResultController {
    private final ResultService resultService;
    public ResultController(ResultService resultService){
        this.resultService=resultService;
    }
    @PostMapping
    public Result addResult(@RequestParam Long id,
                            @RequestParam Long subjectId,
                            @RequestParam int marks,
                            Authentication authentication) {

        boolean isAdmin = authentication.getAuthorities().stream()
                .anyMatch(a -> a.getAuthority().equals("ROLE_ADMIN"));

        return resultService.addResult(
                id, subjectId, marks, authentication.getName(), isAdmin);
    }
    @GetMapping
    public List<Result> getAllResults(){
        return resultService.getAllResults();
    }
    @GetMapping("/{id}")
    public Result getResultById(@PathVariable Long id){
        return resultService.getResultById(id);
    }
    @DeleteMapping("/{id}")
    public String deleteResult(@PathVariable Long id){
        resultService.deleteResult(id);
        return "Result deleted successfully";
    }
    @PutMapping("/{id}")
    public Result updateResult(@PathVariable Long id,
                               @RequestParam int marks,
                               Authentication authentication) {

        boolean isAdmin = authentication.getAuthorities().stream()
                .anyMatch(a -> a.getAuthority().equals("ROLE_ADMIN"));

        return resultService.updateResult(
                id, marks, authentication.getName(), isAdmin);
    }
    @GetMapping("/student/{studentId}/report")
    public StudentReportDTO generateStudentReport(@PathVariable Long studentId){
        return resultService.generateStudentReport(studentId);
    }

    @GetMapping("/my-results")
    public List<Result> getMyResults(Authentication authentication) {
        return resultService.getMyResults(authentication.getName());
    }

    @PutMapping("/{id}/publish")
    public Result publishResult(@PathVariable Long id) {
        return resultService.publishResult(id);
    }

}
