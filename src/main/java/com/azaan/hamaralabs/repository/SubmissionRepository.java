package com.azaan.hamaralabs.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.azaan.hamaralabs.entity.AssignedActivity;
import com.azaan.hamaralabs.entity.Submission;
import com.azaan.hamaralabs.entity.User;

@Repository
public interface SubmissionRepository extends JpaRepository<Submission, Long> {

    List<Submission> findByStudent(User student);

    List<Submission> findByAssignment(AssignedActivity assignment);

    List<Submission> findByStudentId(Long studentId);

    List<Submission> findByAssignmentId(Long assignmentId);

}