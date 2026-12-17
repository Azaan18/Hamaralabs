package com.azaan.hamaralabs.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.azaan.hamaralabs.entity.Activity;
import com.azaan.hamaralabs.entity.AssignedActivity;
import com.azaan.hamaralabs.entity.User;

@Repository
public interface AssignedActivityRepository
        extends JpaRepository<AssignedActivity, Long> {

    List<AssignedActivity> findByStudent(User student);

    List<AssignedActivity> findByActivity(Activity activity);

    List<AssignedActivity> findByStudentId(Long studentId);

    List<AssignedActivity> findByActivityId(Long activityId);

}