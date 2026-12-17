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

import com.azaan.hamaralabs.dto.ActivityRequest;
import com.azaan.hamaralabs.dto.ActivityResponse;
import com.azaan.hamaralabs.service.ActivityService;

@RestController
@RequestMapping("/activities")
@CrossOrigin(origins = "*")
public class ActivityController {

    private final ActivityService activityService;

    public ActivityController(ActivityService activityService) {
        this.activityService = activityService;
    }

    @PostMapping
    public ActivityResponse createActivity(@RequestBody ActivityRequest request) {

        return activityService.createActivity(request);

    }

    @GetMapping("/{id}")
    public ActivityResponse getActivityById(@PathVariable Long id) {

        return activityService.getActivityById(id);

    }

    @GetMapping
    public List<ActivityResponse> getAllActivities() {

        return activityService.getAllActivities();

    }

    @GetMapping("/creator/{createdById}")
    public List<ActivityResponse> getActivitiesByCreator(@PathVariable Long createdById) {

        return activityService.getActivitiesByCreator(createdById);

    }

    @PutMapping("/{id}")
    public ActivityResponse updateActivity(@PathVariable Long id,
                                           @RequestBody ActivityRequest request) {

        return activityService.updateActivity(id, request);

    }

    @DeleteMapping("/{id}")
    public String deleteActivity(@PathVariable Long id) {

        activityService.deleteActivity(id);

        return "Activity Deleted Successfully";
    }

}