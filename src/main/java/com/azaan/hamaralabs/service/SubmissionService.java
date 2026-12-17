package com.azaan.hamaralabs.service;

import java.util.List;

import com.azaan.hamaralabs.dto.SubmissionRequest;
import com.azaan.hamaralabs.dto.SubmissionResponse;

public interface SubmissionService {

    SubmissionResponse createSubmission(
            SubmissionRequest request);

    SubmissionResponse getSubmissionById(Long id);

    List<SubmissionResponse> getAllSubmissions();

    List<SubmissionResponse> getSubmissionsByStudent(
            Long studentId);

    List<SubmissionResponse> getSubmissionsByAssignment(
            Long assignmentId);

    SubmissionResponse reviewSubmission(
            Long id,
            Integer marks,
            String feedback);

    void deleteSubmission(Long id);

}