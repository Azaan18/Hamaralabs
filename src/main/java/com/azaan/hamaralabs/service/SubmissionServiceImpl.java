package com.azaan.hamaralabs.service;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

import org.springframework.stereotype.Service;

import com.azaan.hamaralabs.dto.SubmissionRequest;
import com.azaan.hamaralabs.dto.SubmissionResponse;
import com.azaan.hamaralabs.entity.AssignedActivity;
import com.azaan.hamaralabs.entity.Submission;
import com.azaan.hamaralabs.entity.SubmissionStatus;
import com.azaan.hamaralabs.entity.User;
import com.azaan.hamaralabs.repository.AssignedActivityRepository;
import com.azaan.hamaralabs.repository.SubmissionRepository;
import com.azaan.hamaralabs.repository.UserRepository;

@Service
public class SubmissionServiceImpl implements SubmissionService {

    private final SubmissionRepository submissionRepository;
    private final AssignedActivityRepository assignedActivityRepository;
    private final UserRepository userRepository;

    public SubmissionServiceImpl(
            SubmissionRepository submissionRepository,
            AssignedActivityRepository assignedActivityRepository,
            UserRepository userRepository) {

        this.submissionRepository = submissionRepository;
        this.assignedActivityRepository = assignedActivityRepository;
        this.userRepository = userRepository;
    }

    @Override
    public SubmissionResponse createSubmission(SubmissionRequest request) {

        AssignedActivity assignment =
                assignedActivityRepository.findById(request.getAssignmentId()).orElse(null);

        User student =
                userRepository.findById(request.getStudentId()).orElse(null);

        if (assignment == null || student == null) {
            return null;
        }

        Submission submission = new Submission();

        submission.setAssignment(assignment);
        submission.setStudent(student);
        submission.setFileName(request.getFileName());
        submission.setFilePath(request.getFilePath());
        submission.setRemarks(request.getRemarks());
        submission.setSubmittedAt(LocalDateTime.now());
        submission.setStatus(SubmissionStatus.SUBMITTED);

        Submission savedSubmission = submissionRepository.save(submission);

        assignment.setStatus(com.azaan.hamaralabs.entity.AssignmentStatus.SUBMITTED);
        assignedActivityRepository.save(assignment);

        return convertToResponse(savedSubmission);
    }

    @Override
    public SubmissionResponse getSubmissionById(Long id) {

        Submission submission =
                submissionRepository.findById(id).orElse(null);

        if (submission == null) {
            return null;
        }

        return convertToResponse(submission);
    }

    @Override
    public List<SubmissionResponse> getAllSubmissions() {

        List<Submission> submissions = submissionRepository.findAll();

        List<SubmissionResponse> responses = new ArrayList<>();

        for (Submission submission : submissions) {
            responses.add(convertToResponse(submission));
        }

        return responses;
    }

    @Override
    public List<SubmissionResponse> getSubmissionsByStudent(Long studentId) {

        List<Submission> submissions =
                submissionRepository.findByStudentId(studentId);

        List<SubmissionResponse> responses = new ArrayList<>();

        for (Submission submission : submissions) {
            responses.add(convertToResponse(submission));
        }

        return responses;
    }

    @Override
    public List<SubmissionResponse> getSubmissionsByAssignment(Long assignmentId) {

        List<Submission> submissions =
                submissionRepository.findByAssignmentId(assignmentId);

        List<SubmissionResponse> responses = new ArrayList<>();

        for (Submission submission : submissions) {
            responses.add(convertToResponse(submission));
        }

        return responses;
    }

    @Override
    public SubmissionResponse reviewSubmission(Long id,
                                               Integer marks,
                                               String feedback) {

        Submission submission =
                submissionRepository.findById(id).orElse(null);

        if (submission == null) {
            return null;
        }

        submission.setMarks(marks);
        submission.setFeedback(feedback);
        submission.setStatus(SubmissionStatus.REVIEWED);

        Submission updatedSubmission =
                submissionRepository.save(submission);

        AssignedActivity reviewed = submission.getAssignment();
        reviewed.setStatus(com.azaan.hamaralabs.entity.AssignmentStatus.COMPLETED);
        assignedActivityRepository.save(reviewed);

        return convertToResponse(updatedSubmission);
    }

    @Override
    public void deleteSubmission(Long id) {

        submissionRepository.deleteById(id);

    }

    private SubmissionResponse convertToResponse(Submission submission) {

        SubmissionResponse response = new SubmissionResponse();

        response.setId(submission.getId());
        response.setAssignmentId(submission.getAssignment().getId());
        response.setStudentId(submission.getStudent().getId());
        response.setStudentName(submission.getStudent().getName());
        response.setFileName(submission.getFileName());
        response.setFilePath(submission.getFilePath());
        response.setSubmittedAt(submission.getSubmittedAt());
        response.setRemarks(submission.getRemarks());
        response.setMarks(submission.getMarks());
        response.setFeedback(submission.getFeedback());
        response.setStatus(submission.getStatus());

        return response;
    }
}