package com.azaan.hamaralabs.service;

import java.util.ArrayList;
import java.util.List;

import org.springframework.stereotype.Service;

import com.azaan.hamaralabs.dto.ActivityRequest;
import com.azaan.hamaralabs.dto.ActivityResponse;
import com.azaan.hamaralabs.entity.Activity;
import com.azaan.hamaralabs.entity.User;
import com.azaan.hamaralabs.repository.ActivityRepository;
import com.azaan.hamaralabs.repository.UserRepository;

@Service
public class ActivityServiceImpl implements ActivityService {

    private final ActivityRepository activityRepository;
    private final UserRepository userRepository;

    public ActivityServiceImpl(ActivityRepository activityRepository,
                               UserRepository userRepository) {
        this.activityRepository = activityRepository;
        this.userRepository = userRepository;
    }

    @Override
    public ActivityResponse createActivity(ActivityRequest request) {

        User user = userRepository.findById(request.getCreatedById()).orElse(null);

        if (user == null) {
            return null;
        }

        Activity activity = new Activity();

        activity.setTitle(request.getTitle());
        activity.setIntroduction(request.getIntroduction());
        activity.setGoals(request.getGoals());
        activity.setMaterials(request.getMaterials());
        activity.setCreatedBy(user);
        activity.setInstructions(request.getInstructions());
        activity.setObservations(request.getObservations());
        activity.setTips(request.getTips());
        activity.setExtensions(request.getExtensions());
        activity.setResources(request.getResources());
        activity.setComments(request.getComments());

        Activity savedActivity = activityRepository.save(activity);

        return convertToResponse(savedActivity);
    }

    @Override
    public ActivityResponse getActivityById(Long id) {

        Activity activity = activityRepository.findById(id).orElse(null);

        if (activity == null) {
            return null;
        }

        return convertToResponse(activity);
    }

    @Override
    public List<ActivityResponse> getAllActivities() {

        List<Activity> activities = activityRepository.findAll();
        List<ActivityResponse> responses = new ArrayList<>();

        for (Activity activity : activities) {
            responses.add(convertToResponse(activity));
        }

        return responses;
    }

    @Override
    public List<ActivityResponse> getActivitiesByCreator(Long createdById) {

        User user = userRepository.findById(createdById).orElse(null);

        if (user == null) {
            return new ArrayList<>();
        }

        List<Activity> activities = activityRepository.findByCreatedBy(user);
        List<ActivityResponse> responses = new ArrayList<>();

        for (Activity activity : activities) {
            responses.add(convertToResponse(activity));
        }

        return responses;
    }

    @Override
    public ActivityResponse updateActivity(Long id, ActivityRequest request) {

        Activity activity = activityRepository.findById(id).orElse(null);

        if (activity == null) {
            return null;
        }

        activity.setTitle(request.getTitle());
        activity.setIntroduction(request.getIntroduction());
        activity.setGoals(request.getGoals());
        activity.setMaterials(request.getMaterials());
        activity.setInstructions(request.getInstructions());
        activity.setObservations(request.getObservations());
        activity.setTips(request.getTips());
        activity.setExtensions(request.getExtensions());
        activity.setResources(request.getResources());
        activity.setComments(request.getComments());

        Activity updatedActivity = activityRepository.save(activity);

        return convertToResponse(updatedActivity);
    }

    @Override
    public void deleteActivity(Long id) {

        activityRepository.deleteById(id);

    }

    private ActivityResponse convertToResponse(Activity activity) {

        ActivityResponse response = new ActivityResponse();

        response.setId(activity.getId());
        response.setTitle(activity.getTitle());
        response.setIntroduction(activity.getIntroduction());
        response.setGoals(activity.getGoals());
        response.setMaterials(activity.getMaterials());

        response.setCreatedById(activity.getCreatedBy().getId());
        response.setCreatedByName(activity.getCreatedBy().getName());

        response.setInstructions(activity.getInstructions());
        response.setObservations(activity.getObservations());
        response.setTips(activity.getTips());
        response.setExtensions(activity.getExtensions());
        response.setResources(activity.getResources());
        response.setComments(activity.getComments());
        response.setAssignedOn(activity.getAssignedOn());

        return response;
    }
}