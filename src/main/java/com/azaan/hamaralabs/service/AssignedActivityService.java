package com.azaan.hamaralabs.service;

import java.util.List;

import com.azaan.hamaralabs.dto.AssignedActivityRequest;
import com.azaan.hamaralabs.dto.AssignedActivityResponse;

public interface AssignedActivityService {

    AssignedActivityResponse assignActivity(
            AssignedActivityRequest request);

    AssignedActivityResponse getAssignmentById(Long id);

    List<AssignedActivityResponse> getAllAssignments();

    List<AssignedActivityResponse> getAssignmentsByStudent(
            Long studentId);

    List<AssignedActivityResponse> getAssignmentsByActivity(
            Long activityId);

    AssignedActivityResponse updateAssignment(
            Long id,
            AssignedActivityRequest request);

    void deleteAssignment(Long id);

}