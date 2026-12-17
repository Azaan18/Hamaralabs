package com.azaan.hamaralabs.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.azaan.hamaralabs.entity.Activity;
import com.azaan.hamaralabs.entity.User;

@Repository
public interface ActivityRepository extends JpaRepository<Activity, Long> {

    List<Activity> findByCreatedBy(User user);

}