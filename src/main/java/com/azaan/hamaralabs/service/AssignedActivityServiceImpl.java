package com.azaan.hamaralabs.service;

import java.util.ArrayList;
import java.util.List;

import org.springframework.stereotype.Service;

import com.azaan.hamaralabs.dto.AssignedActivityRequest;
import com.azaan.hamaralabs.dto.AssignedActivityResponse;
import com.azaan.hamaralabs.entity.Activity;
import com.azaan.hamaralabs.entity.AssignedActivity;
import com.azaan.hamaralabs.entity.AssignmentStatus;
import com.azaan.hamaralabs.entity.User;
import com.azaan.hamaralabs.repository.ActivityRepository;
import com.azaan.hamaralabs.repository.AssignedActivityRepository;
import com.azaan.hamaralabs.repository.UserRepository;

@Service
public class AssignedActivityServiceImpl implements AssignedActivityService {

    private final AssignedActivityRepository assignedActivityRepository;
    private final ActivityRepository activityRepository;
    private final UserRepository userRepository;

    public AssignedActivityServiceImpl(
            AssignedActivityRepository assignedActivityRepository,
            ActivityRepository activityRepository,
            UserRepository userRepository) {

        this.assignedActivityRepository = assignedActivityRepository;
        this.activityRepository = activityRepository;
        this.userRepository = userRepository;
    }

    @Override
    public AssignedActivityResponse assignActivity(AssignedActivityRequest request) {

        Activity activity = activityRepository.findById(request.getActivityId()).orElse(null);

        User student = userRepository.findById(request.getStudentId()).orElse(null);

        if (activity == null || student == null) {
            return null;
        }

        AssignedActivity assignedActivity = new AssignedActivity();

        assignedActivity.setActivity(activity);
        assignedActivity.setStudent(student);
        assignedActivity.setAssignedDate(request.getAssignedDate());
        assignedActivity.setStatus(AssignmentStatus.PENDING);

        AssignedActivity savedAssignment =
                assignedActivityRepository.save(assignedActivity);

        return convertToResponse(savedAssignment);
    }

    @Override
    public AssignedActivityResponse getAssignmentById(Long id) {

        AssignedActivity assignment =
                assignedActivityRepository.findById(id).orElse(null);

        if (assignment == null) {
            return null;
        }

        return convertToResponse(assignment);
    }

    @Override
    public List<AssignedActivityResponse> getAllAssignments() {

        List<AssignedActivity> assignments =
                assignedActivityRepository.findAll();

        List<AssignedActivityResponse> responses =
                new ArrayList<>();

        for (AssignedActivity assignment : assignments) {
            responses.add(convertToResponse(assignment));
        }

        return responses;
    }

    @Override
    public List<AssignedActivityResponse> getAssignmentsByStudent(Long studentId) {

        List<AssignedActivity> assignments =
                assignedActivityRepository.findByStudentId(studentId);

        List<AssignedActivityResponse> responses =
                new ArrayList<>();

        for (AssignedActivity assignment : assignments) {
            responses.add(convertToResponse(assignment));
        }

        return responses;
    }

    @Override
    public List<AssignedActivityResponse> getAssignmentsByActivity(Long activityId) {

        List<AssignedActivity> assignments =
                assignedActivityRepository.findByActivityId(activityId);

        List<AssignedActivityResponse> responses =
                new ArrayList<>();

        for (AssignedActivity assignment : assignments) {
            responses.add(convertToResponse(assignment));
        }

        return responses;
    }

    @Override
    public AssignedActivityResponse updateAssignment(Long id,
            AssignedActivityRequest request) {

        AssignedActivity assignment =
                assignedActivityRepository.findById(id).orElse(null);

        if (assignment == null) {
            return null;
        }

        Activity activity =
                activityRepository.findById(request.getActivityId()).orElse(null);

        User student =
                userRepository.findById(request.getStudentId()).orElse(null);

        if (activity == null || student == null) {
            return null;
        }

        assignment.setActivity(activity);
        assignment.setStudent(student);
        assignment.setAssignedDate(request.getAssignedDate());

        AssignedActivity updated =
                assignedActivityRepository.save(assignment);

        return convertToResponse(updated);
    }

    @Override
    public void deleteAssignment(Long id) {

        assignedActivityRepository.deleteById(id);

    }

    private AssignedActivityResponse convertToResponse(
            AssignedActivity assignment) {

        AssignedActivityResponse response =
                new AssignedActivityResponse();

        response.setId(assignment.getId());

        response.setActivityId(
                assignment.getActivity().getId());

        response.setActivityTitle(
                assignment.getActivity().getTitle());

        response.setStudentId(
                assignment.getStudent().getId());

        response.setStudentName(
                assignment.getStudent().getName());

        response.setAssignedDate(
                assignment.getAssignedDate());

        response.setStatus(
                assignment.getStatus());

        return response;
    }

}