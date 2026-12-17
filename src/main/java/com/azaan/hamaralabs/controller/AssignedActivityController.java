package com.azaan.hamaralabs.controller;

import java.util.List;

import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.azaan.hamaralabs.dto.AssignedActivityRequest;
import com.azaan.hamaralabs.dto.AssignedActivityResponse;
import com.azaan.hamaralabs.service.AssignedActivityService;

@RestController
@RequestMapping("/assigned-activities")
@CrossOrigin(origins = "*")
public class AssignedActivityController {

    private final AssignedActivityService assignedActivityService;

    public AssignedActivityController(
            AssignedActivityService assignedActivityService) {

        this.assignedActivityService = assignedActivityService;
    }

    @PostMapping
    public AssignedActivityResponse assignActivity(
            @RequestBody AssignedActivityRequest request) {

        return assignedActivityService.assignActivity(request);
    }

    @GetMapping("/{id}")
    public AssignedActivityResponse getAssignmentById(
            @PathVariable Long id) {

        return assignedActivityService.getAssignmentById(id);
    }

    @GetMapping
    public List<AssignedActivityResponse> getAllAssignments() {

        return assignedActivityService.getAllAssignments();
    }

    @GetMapping("/student/{studentId}")
    public List<AssignedActivityResponse> getAssignmentsByStudent(
            @PathVariable Long studentId) {

        return assignedActivityService.getAssignmentsByStudent(studentId);
    }

    @GetMapping("/activity/{activityId}")
    public List<AssignedActivityResponse> getAssignmentsByActivity(
            @PathVariable Long activityId) {

        return assignedActivityService.getAssignmentsByActivity(activityId);
    }

    @PutMapping("/{id}")
    public AssignedActivityResponse updateAssignment(
            @PathVariable Long id,
            @RequestBody AssignedActivityRequest request) {

        return assignedActivityService.updateAssignment(id, request);
    }

    @DeleteMapping("/{id}")
    public String deleteAssignment(@PathVariable Long id) {

        assignedActivityService.deleteAssignment(id);

        return "Assignment Deleted Successfully";
    }

}