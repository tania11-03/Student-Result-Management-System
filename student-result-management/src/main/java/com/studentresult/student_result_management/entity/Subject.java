package com.studentresult.student_result_management.entity;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Positive;

@Entity
public class Subject {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "subject_id")
    private Long subjectId;
    @NotBlank(message = "Subject name cannot be empty")
    private String subjectName;
    @NotBlank(message = "Subject code cannot be empty")
    private String subjectCode;
    @Positive(message = "Maximum marks must be greater than zero")
    private int maxMarks;
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "teacher_id")
    private User teacher;
    public Subject(){

    }
    public Subject( String subjectName, String subjectCode, int maxMarks) {

       this. subjectName = subjectName;
     this.   subjectCode = subjectCode;
      this.  maxMarks = maxMarks;
    }

    public Long getId() {
        return subjectId;
    }



    public String getSubjectName() {
        return subjectName;
    }

    public void setSubjectName(String subjectName) {
        this.subjectName = subjectName;
    }

    public String getSubjectCode() {
        return subjectCode;
    }

    public void setSubjectCode(String subjectCode) {
       this. subjectCode = subjectCode;
    }

    public int getmaxMarks() {
        return maxMarks;
    }

    public void setmaxMarks(int maxMarks) {
       this. maxMarks = maxMarks;
    }

    public User getTeacher() {
        return teacher;
    }

    public void setTeacher(User teacher) {
        this.teacher = teacher;
    }
}
