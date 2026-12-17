package com.azaan.hamaralabs.service;

import java.util.List;

import com.azaan.hamaralabs.dto.ActivityRequest;
import com.azaan.hamaralabs.dto.ActivityResponse;

public interface ActivityService {

    ActivityResponse createActivity(ActivityRequest request);

    ActivityResponse getActivityById(Long id);

    List<ActivityResponse> getAllActivities();

    List<ActivityResponse> getActivitiesByCreator(Long createdById);

    ActivityResponse updateActivity(Long id, ActivityRequest request);

    void deleteActivity(Long id);

}