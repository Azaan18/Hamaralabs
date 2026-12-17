package com.azaan.hamaralabs.dto;

import java.time.LocalDate;

public class AssignedActivityRequest {

    private Long activityId;

    private Long studentId;

    private LocalDate assignedDate;

    public AssignedActivityRequest() {
    }

    public AssignedActivityRequest(Long activityId,
                                   Long studentId,
                                   LocalDate assignedDate) {

        this.activityId = activityId;
        this.studentId = studentId;
        this.assignedDate = assignedDate;
    }

    public Long getActivityId() {
        return activityId;
    }

    public void setActivityId(Long activityId) {
        this.activityId = activityId;
    }

    public Long getStudentId() {
        return studentId;
    }

    public void setStudentId(Long studentId) {
        this.studentId = studentId;
    }

    public LocalDate getAssignedDate() {
        return assignedDate;
    }

    public void setAssignedDate(LocalDate assignedDate) {
        this.assignedDate = assignedDate;
    }
}