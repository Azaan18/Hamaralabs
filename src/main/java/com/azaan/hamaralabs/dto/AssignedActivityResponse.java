package com.azaan.hamaralabs.dto;

import java.time.LocalDate;

import com.azaan.hamaralabs.entity.AssignmentStatus;

public class AssignedActivityResponse {

    private Long id;

    private Long activityId;

    private String activityTitle;

    private Long studentId;

    private String studentName;

    private LocalDate assignedDate;

    private AssignmentStatus status;

    public AssignedActivityResponse() {
    }

    public AssignedActivityResponse(Long id,
                                    Long activityId,
                                    String activityTitle,
                                    Long studentId,
                                    String studentName,
                                    LocalDate assignedDate,
                                    AssignmentStatus status) {

        this.id = id;
        this.activityId = activityId;
        this.activityTitle = activityTitle;
        this.studentId = studentId;
        this.studentName = studentName;
        this.assignedDate = assignedDate;
        this.status = status;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public Long getActivityId() {
        return activityId;
    }

    public void setActivityId(Long activityId) {
        this.activityId = activityId;
    }

    public String getActivityTitle() {
        return activityTitle;
    }

    public void setActivityTitle(String activityTitle) {
        this.activityTitle = activityTitle;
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

    public LocalDate getAssignedDate() {
        return assignedDate;
    }

    public void setAssignedDate(LocalDate assignedDate) {
        this.assignedDate = assignedDate;
    }

    public AssignmentStatus getStatus() {
        return status;
    }

    public void setStatus(AssignmentStatus status) {
        this.status = status;
    }
}