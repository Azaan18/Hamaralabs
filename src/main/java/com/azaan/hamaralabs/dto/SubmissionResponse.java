package com.azaan.hamaralabs.dto;

import java.time.LocalDateTime;

import com.azaan.hamaralabs.entity.SubmissionStatus;

public class SubmissionResponse {

    private Long id;

    private Long assignmentId;

    private Long studentId;

    private String studentName;

    private String fileName;
    private String filePath;

    private LocalDateTime submittedAt;

    private String remarks;

    private Integer marks;

    private String feedback;

    private SubmissionStatus status;

    public SubmissionResponse() {
    }

    public SubmissionResponse(Long id,
                              Long assignmentId,
                              Long studentId,
                              String studentName,
                              String fileName,
                              LocalDateTime submittedAt,
                              String remarks,
                              Integer marks,
                              String feedback,
                              SubmissionStatus status) {
        this.id = id;
        this.assignmentId = assignmentId;
        this.studentId = studentId;
        this.studentName = studentName;
        this.fileName = fileName;
        this.submittedAt = submittedAt;
        this.remarks = remarks;
        this.marks = marks;
        this.feedback = feedback;
        this.status = status;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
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

    public String getStudentName() {
        return studentName;
    }

    public void setStudentName(String studentName) {
        this.studentName = studentName;
    }

    public String getFileName() {
        return fileName;
    }

    public void setFileName(String fileName) {
        this.fileName = fileName;
    }

    public LocalDateTime getSubmittedAt() {
        return submittedAt;
    }

    public void setSubmittedAt(LocalDateTime submittedAt) {
        this.submittedAt = submittedAt;
    }

    public String getRemarks() {
        return remarks;
    }

    public void setRemarks(String remarks) {
        this.remarks = remarks;
    }

    public Integer getMarks() {
        return marks;
    }

    public void setMarks(Integer marks) {
        this.marks = marks;
    }

    public String getFeedback() {
        return feedback;
    }

    public void setFeedback(String feedback) {
        this.feedback = feedback;
    }

    public SubmissionStatus getStatus() {
        return status;
    }

    public void setStatus(SubmissionStatus status) {
        this.status = status;
    }

    public String getFilePath() {
        return filePath;
    }

    public void setFilePath(String filePath) {
        this.filePath = filePath;
    }
}
