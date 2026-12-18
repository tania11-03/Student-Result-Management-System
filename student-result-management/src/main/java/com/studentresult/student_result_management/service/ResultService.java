package com.studentresult.student_result_management.service;

import com.studentresult.student_result_management.DTO.StudentReportDTO;
import com.studentresult.student_result_management.DTO.SubjectMarksDTO;
import com.studentresult.student_result_management.entity.Result;
import com.studentresult.student_result_management.entity.Student;
import com.studentresult.student_result_management.entity.Subject;
import com.studentresult.student_result_management.entity.User;
import com.studentresult.student_result_management.excepton.ResourceNotFoundException;
import com.studentresult.student_result_management.repository.ResultRepository;
import com.studentresult.student_result_management.repository.StudentRepository;
import com.studentresult.student_result_management.repository.SubjectRepository;
import com.studentresult.student_result_management.repository.UserRepository;

import org.springframework.security.access.AccessDeniedException;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class ResultService {

    private final ResultRepository resultRepository;
    private final StudentRepository studentRepository;
    private final SubjectRepository subjectRepository;
    private final UserRepository userRepository;

    public ResultService(ResultRepository resultRepository,
                         StudentRepository studentRepository,
                         SubjectRepository subjectRepository,
                         UserRepository userRepository) {

        this.resultRepository = resultRepository;
        this.studentRepository = studentRepository;
        this.subjectRepository = subjectRepository;
        this.userRepository = userRepository;
    }

    // Add result
    public Result addResult(Long id, Long subjectId, int marks,
                            String username, boolean isAdmin) {

        Student student = studentRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Student not found"));

        Subject subject = subjectRepository.findById(subjectId)
                .orElseThrow(() -> new ResourceNotFoundException("Subject not found"));

        checkTeacherAccess(subject, username, isAdmin);

        validateMarks(marks, subject.getmaxMarks());

        if (resultRepository.existsByStudent_IdAndSubject_SubjectId(id, subjectId)) {
            throw new IllegalArgumentException(
                    "Result already exists for this student and subject");
        }

        Result result = new Result();
        result.setStudent(student);
        result.setSubject(subject);
        result.setMarksObtained(marks);

        return resultRepository.save(result);
    }

    // Get all results
    public List<Result> getAllResults() {
        return resultRepository.findAll();
    }

    // Get result by ID
    public Result getResultById(Long id) {
        return resultRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Result not found"));
    }

    // Delete result
    public void deleteResult(Long id) {
        Result result = resultRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Result not found"));

        resultRepository.delete(result);
    }

    // Update result
    public Result updateResult(Long id, int newMarks,
                               String username, boolean isAdmin) {

        Result result = resultRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Result not found"));

        checkTeacherAccess(result.getSubject(), username, isAdmin);

        validateMarks(newMarks, result.getSubject().getmaxMarks());

        result.setMarksObtained(newMarks);

        return resultRepository.save(result);
    }

    // Validate marks
    private void validateMarks(int marks, int maxMarks) {

        if (marks < 0 || marks > maxMarks) {
            throw new IllegalArgumentException(
                    "Marks must be between 0 and " + maxMarks);
        }
    }

    // Generate student report
    public StudentReportDTO generateStudentReport(Long studentId) {

        List<Result> results = resultRepository.findByStudent_Id(studentId);

        if (results.isEmpty()) {
            throw new ResourceNotFoundException(
                    "No results found for this student");
        }

        int totalMarks = 0;
        int maxTotalMarks = 0;

        double totalGradePoints = 0;

        boolean passed = true;

        List<SubjectMarksDTO> subjectList = new ArrayList<>();

        for (Result result : results) {

            int marks = result.getMarksObtained();
            int maxMarks = result.getSubject().getmaxMarks();

            totalMarks += marks;
            maxTotalMarks += maxMarks;

            if (marks * 100 < maxMarks * 40) {
                passed = false;
            }

            double gradePoint = calculateGradePoint(marks, maxMarks);

            totalGradePoints += gradePoint;

            SubjectMarksDTO subject = new SubjectMarksDTO(
                    result.getSubject().getSubjectName(),
                    marks,
                    maxMarks,
                    gradePoint
            );

            subjectList.add(subject);
        }

        double percentage = (totalMarks * 100.0) / maxTotalMarks;

        percentage = Math.round(percentage * 100.0) / 100.0;

        double gpa = totalGradePoints / results.size();

        gpa = Math.round(gpa * 100.0) / 100.0;

        String status = passed ? "PASS" : "FAIL";

        return new StudentReportDTO(
                studentId,
                results.get(0).getStudent().getName(),
                subjectList,
                totalMarks,
                maxTotalMarks,
                percentage,
                gpa,
                status
        );
    }

    // Calculate grade point on a 10-point scale
    private double calculateGradePoint(int marks, int maxMarks) {

        double percentage = (marks * 100.0) / maxMarks;

        if (percentage >= 90) {
            return 10.0;
        } else if (percentage >= 80) {
            return 9.0;
        } else if (percentage >= 70) {
            return 8.0;
        } else if (percentage >= 60) {
            return 7.0;
        } else if (percentage >= 50) {
            return 6.0;
        } else if (percentage >= 40) {
            return 5.0;
        } else {
            return 0.0;
        }
    }

    // Check teacher authorization
    private void checkTeacherAccess(Subject subject,
                                    String username,
                                    boolean isAdmin) {

        if (isAdmin) {
            return;
        }

        if (subject.getTeacher() == null ||
                !username.equals(subject.getTeacher().getUserName())) {

            throw new AccessDeniedException(
                    "You are not authorized to manage this subject's results");
        }
    }

    // Get logged-in student's results
    public List<Result> getMyResults(String username) {

        User user = userRepository.findByUserName(username)
                .orElseThrow(() -> new ResourceNotFoundException("User not found"));

        Student student = studentRepository.findByEmail(user.getEmail())
                .orElseThrow(() -> new ResourceNotFoundException(
                        "Student record not found"));

        return resultRepository.findByStudent_IdAndPublishedTrue(student.getId());
    }


    public Result publishResult(Long id) {

        Result result = resultRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Result not found"));

        result.setPublished(true);

        return resultRepository.save(result);
    }
}