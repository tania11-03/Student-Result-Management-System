
package com.studentresult.student_result_management.service;

import com.studentresult.student_result_management.entity.*;
import com.studentresult.student_result_management.repository.*;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;

import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class ResultServiceTest {

    @Mock
    private ResultRepository resultRepository;

    @Mock
    private StudentRepository studentRepository;

    @Mock
    private SubjectRepository subjectRepository;

    @Mock
    private UserRepository userRepository;

    @InjectMocks
    private ResultService resultService;


    // Test 1: Adding valid marks

    @Test
    void testAddValidResult() {

        Student student = new Student();
        Subject subject = new Subject();

        subject.setmaxMarks(100);

        when(studentRepository.findById(1L))
                .thenReturn(Optional.of(student));

        when(subjectRepository.findById(1L))
                .thenReturn(Optional.of(subject));

        when(resultRepository.existsByStudent_IdAndSubject_SubjectId(1L, 1L))
                .thenReturn(false);

        Result result = new Result();

        when(resultRepository.save(any(Result.class)))
                .thenReturn(result);

        Result savedResult = resultService.addResult(
                1L, 1L, 85, "admin", true
        );

        assertNotNull(savedResult);

        verify(resultRepository, times(1))
                .save(any(Result.class));
    }


    // Test 2: Marks greater than maximum

    @Test
    void testAddInvalidMarks() {

        Student student = new Student();
        Subject subject = new Subject();

        subject.setmaxMarks(100);

        when(studentRepository.findById(1L))
                .thenReturn(Optional.of(student));

        when(subjectRepository.findById(1L))
                .thenReturn(Optional.of(subject));

        assertThrows(IllegalArgumentException.class, () -> {
            resultService.addResult(
                    1L, 1L, 120, "admin", true
            );
        });

        verify(resultRepository, never())
                .save(any(Result.class));
    }


    // Test 3: Duplicate result

    @Test
    void testDuplicateResult() {

        Student student = new Student();
        Subject subject = new Subject();

        subject.setmaxMarks(100);

        when(studentRepository.findById(1L))
                .thenReturn(Optional.of(student));

        when(subjectRepository.findById(1L))
                .thenReturn(Optional.of(subject));

        when(resultRepository.existsByStudent_IdAndSubject_SubjectId(1L, 1L))
                .thenReturn(true);

        assertThrows(IllegalArgumentException.class, () -> {
            resultService.addResult(
                    1L, 1L, 85, "admin", true
            );
        });

        verify(resultRepository, never())
                .save(any(Result.class));
    }


    // Test 4: Publishing a result

    @Test
    void testPublishResult() {

        Result result = new Result();

        when(resultRepository.findById(1L))
                .thenReturn(Optional.of(result));

        when(resultRepository.save(result))
                .thenReturn(result);

        Result publishedResult = resultService.publishResult(1L);

        assertTrue(publishedResult.isPublished());

        verify(resultRepository, times(1))
                .save(result);
    }

    @Test
    void testGenerateStudentReport() {

        Student student = new Student();
        student.setId(1L);
        student.setName("Rahul Sharma");

        Subject subject = new Subject();
        subject.setSubjectName("Java Programming");
        subject.setmaxMarks(100);

        Result result = new Result();
        result.setStudent(student);
        result.setSubject(subject);
        result.setMarksObtained(85);

//        when(studentRepository.findById(1L))
               // .thenReturn(Optional.of(student));

        when(resultRepository.findByStudent_Id(1L))
                .thenReturn(java.util.List.of(result));

        var report = resultService.generateStudentReport(1L);

        assertNotNull(report);
        assertEquals("Rahul Sharma", report.getStudentName());
        assertEquals(85, report.getTotalMarks());
        assertEquals(85.0, report.getPercentage(), 0.01);
        assertEquals(9.0, report.getGpa(), 0.01);
        assertEquals("PASS", report.getStatus());
    }

    @Test
    void testNegativeMarks() {

        Student student = new Student();
        Subject subject = new Subject();

        subject.setmaxMarks(100);

        when(studentRepository.findById(1L))
                .thenReturn(Optional.of(student));

        when(subjectRepository.findById(1L))
                .thenReturn(Optional.of(subject));

        assertThrows(IllegalArgumentException.class, () -> {
            resultService.addResult(
                    1L, 1L, -5, "admin", true
            );
        });

        verify(resultRepository, never())
                .save(any(Result.class));
    }

}