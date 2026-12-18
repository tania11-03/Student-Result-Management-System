package com.studentresult.student_result_management.DTO;

public class SubjectMarksDTO {
    private String subjectName;
    private int marksObtained;
    private int maxMarks;
    private double gradePoint;

    public SubjectMarksDTO(String subjectName, int marksObtained, int maxMarks,double gradePoint) {
        this.subjectName = subjectName;
        this.marksObtained = marksObtained;
        this.maxMarks = maxMarks;
        this.gradePoint=gradePoint;
    }
    public String getSubjectName(){
        return subjectName;
    }
    public int getMarksObtained(){
        return marksObtained;
    }
    public int getMaxMarks(){
        return maxMarks;
    }

    public double getGradePoint() {
        return gradePoint;
    }


}
