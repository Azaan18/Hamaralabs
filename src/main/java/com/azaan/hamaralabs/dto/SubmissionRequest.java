package com.azaan.hamaralabs.dto;

public class SubmissionRequest {

    private Long assignmentId;

    private Long studentId;

    private String fileName;
    private String filePath;

    private String remarks;

    public SubmissionRequest() {
    }

    public SubmissionRequest(Long assignmentId,
                             Long studentId,
                             String fileName,
                             String remarks) {
        this.assignmentId = assignmentId;
        this.studentId = studentId;
        this.fileName = fileName;
        this.remarks = remarks;
    }

    public Long getAssignmentId() {
        return assignmentId;
    }

    public void setAssignmentId(Long assignmentId) {
        this.assignmentId = assignmentId;
    }

    public Long getStudentId() {
        return studentId;
    }

    public void setStudentId(Long studentId) {
        this.studentId = studentId;
    }

    public String getFileName() {
        return fileName;
    }

    public void setFileName(String fileName) {
        this.fileName = fileName;
    }

    public String getRemarks() {
        return remarks;
    }

    public void setRemarks(String remarks) {
        this.remarks = remarks;
    }

    public String getFilePath() {
        return filePath;
    }

    public void setFilePath(String filePath) {
        this.filePath = filePath;
    }
}
