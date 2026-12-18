package com.studentresult.student_result_management.DTO;

import java.util.List;

public class StudentReportDTO {
    private Long studentId;
    private String studentName;
    private List<SubjectMarksDTO> subjects;
    private int totalMarks;
    private int maxTotalMarks;
    private double percentage;
    private double gpa;
    private String status;

    public StudentReportDTO(Long studentId, String studentName, List<SubjectMarksDTO> subjects,
                            int totalMarks, int maxTotalMarks, double percentage,double gpa, String status) {
        this.studentId = studentId;
        this.studentName = studentName;
        this.subjects = subjects;
        this.totalMarks = totalMarks;
        this.maxTotalMarks = maxTotalMarks;
        this.percentage = percentage;
        this.gpa=gpa;
        this.status = status;
    }
    public Long getStudentId(){
        return studentId;
    }
    public String getStudentName(){
        return studentName;
    }
    public List<SubjectMarksDTO> getSubjects(){
        return subjects;
    }
    public int getTotalMarks(){
        return totalMarks;
    }




    public int getMaxTotalMarks(){
        return maxTotalMarks;
    }
    public double getPercentage(){
        return percentage;
    }
    public double getGpa() {
        return gpa;
    }
    public String getStatus(){
        return status;
    }
}
