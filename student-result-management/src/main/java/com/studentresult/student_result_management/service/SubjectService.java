package com.studentresult.student_result_management.service;

import com.studentresult.student_result_management.entity.Subject;
import com.studentresult.student_result_management.entity.User;
import com.studentresult.student_result_management.excepton.ResourceNotFoundException;
import com.studentresult.student_result_management.repository.SubjectRepository;
import com.studentresult.student_result_management.repository.UserRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class SubjectService {
    private final SubjectRepository subjectRepository;
    private final UserRepository userRepository;
    public SubjectService(SubjectRepository subjectRepository,UserRepository userRepository){
        this.subjectRepository=subjectRepository;
        this.userRepository=userRepository;
    }
    public Subject addSubject(Subject subject){
        return subjectRepository.save(subject);
    }

    public Subject assignTeacher(Long subjectId, Long teacherId) {

        // Find the subject
        Subject subject = subjectRepository.findById(subjectId)
                .orElseThrow(() ->
                        new ResourceNotFoundException("Subject not found"));

        // Find the teacher
        User teacher = userRepository.findById(teacherId)
                .orElseThrow(() ->
                        new ResourceNotFoundException("Teacher not found"));

        // Check whether the user is actually a teacher
        String role = teacher.getRole();

        if (role == null ||
                !(role.equalsIgnoreCase("TEACHER") ||
                        role.equalsIgnoreCase("ROLE_TEACHER"))) {

            throw new IllegalArgumentException(
                    "Selected user is not a teacher");
        }

        // Assign teacher to subject
        subject.setTeacher(teacher);

        // Save updated subject
        return subjectRepository.save(subject);
    }
    public List<Subject> getAllSubjects(){
        return subjectRepository.findAll();
    }
    public Subject getSubjectById(Long subjectId) {
        return subjectRepository.findById(subjectId).orElse(null);
    }
    public void deleteSubject(Long subjectId){
        subjectRepository.deleteById(subjectId);
    }
    public Subject updateSubject(Long subjectId,Subject newSubject){
        Subject existingSubject=subjectRepository.findById(subjectId).
                orElseThrow(()->new ResourceNotFoundException("Subject not found"));
        existingSubject.setSubjectName(newSubject.getSubjectName());
        existingSubject.setSubjectCode(newSubject.getSubjectCode());
        existingSubject.setmaxMarks(newSubject.getmaxMarks());
        return subjectRepository.save(existingSubject);
    }
    public List<Subject> getSubjectsByTeacher(Long teacherId) {
        return subjectRepository.findByTeacherId(teacherId);
    }
    public List<Subject> getMySubjects(String username) {
        return subjectRepository.findByTeacher_UserName(username);
    }
}
