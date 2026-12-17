package com.azaan.hamaralabs.controller;

import java.nio.charset.StandardCharsets;
import java.util.List;

import org.springframework.core.io.Resource;
import org.springframework.http.ContentDisposition;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.multipart.MultipartFile;
import org.springframework.web.server.ResponseStatusException;

import com.azaan.hamaralabs.dto.AssignedActivityResponse;
import com.azaan.hamaralabs.dto.SubmissionRequest;
import com.azaan.hamaralabs.dto.SubmissionResponse;
import com.azaan.hamaralabs.entity.Role;
import com.azaan.hamaralabs.service.AssignedActivityService;
import com.azaan.hamaralabs.service.FileStorageService;
import com.azaan.hamaralabs.service.SubmissionService;

import jakarta.servlet.http.HttpSession;

@RestController
@RequestMapping("/submissions")
@CrossOrigin(origins = "*")
public class SubmissionController {

    private final SubmissionService submissionService;
    private final AssignedActivityService assignedActivityService;
    private final FileStorageService fileStorageService;

    public SubmissionController(SubmissionService submissionService,
                                AssignedActivityService assignedActivityService,
                                FileStorageService fileStorageService) {
        this.submissionService = submissionService;
        this.assignedActivityService = assignedActivityService;
        this.fileStorageService = fileStorageService;
    }

    @PostMapping
    public SubmissionResponse createSubmission(@RequestBody SubmissionRequest request,
                                               HttpSession session) {
        // a student can only submit for an assignment that is theirs
        if (session.getAttribute("userRole") == Role.STUDENT) {
            Long myId = (Long) session.getAttribute("userId");
            AssignedActivityResponse assignment =
                    assignedActivityService.getAssignmentById(request.getAssignmentId());
            if (!myId.equals(request.getStudentId())
                    || assignment == null
                    || !myId.equals(assignment.getStudentId())) {
                throw new ResponseStatusException(HttpStatus.FORBIDDEN,
                        "You can only submit work for your own assignments");
            }
        }
        return submissionService.createSubmission(request);
    }

    // submit with a file picked from the computer
    @PostMapping(value = "/upload", consumes = MediaType.MULTIPART_FORM_DATA_VALUE)
    public SubmissionResponse uploadSubmission(@RequestParam Long assignmentId,
                                               @RequestParam(required = false) String remarks,
                                               @RequestParam("file") MultipartFile file,
                                               HttpSession session) {
        AssignedActivityResponse assignment = assignedActivityService.getAssignmentById(assignmentId);
        if (assignment == null) {
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, "Assignment not found");
        }

        Long myId = (Long) session.getAttribute("userId");
        if (session.getAttribute("userRole") == Role.STUDENT && !myId.equals(assignment.getStudentId())) {
            throw new ResponseStatusException(HttpStatus.FORBIDDEN,
                    "You can only submit work for your own assignments");
        }

        if (file.isEmpty()) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Please choose a file to upload");
        }

        // keep just the file name, without any folders in it
        String originalName = file.getOriginalFilename();
        if (originalName == null || originalName.isBlank()) {
            originalName = "file";
        }
        originalName = originalName.replace("\\", "/");
        originalName = originalName.substring(originalName.lastIndexOf('/') + 1);
        if (originalName.length() > 200) {
            originalName = originalName.substring(originalName.length() - 200);
        }

        SubmissionRequest request = new SubmissionRequest(
                assignmentId, assignment.getStudentId(), originalName, remarks);
        request.setFilePath(fileStorageService.save(file));
        return submissionService.createSubmission(request);
    }

    // download the file of a submission (admin, or the student who sent it)
    @GetMapping("/{id}/file")
    public ResponseEntity<Resource> downloadFile(@PathVariable Long id, HttpSession session) {
        SubmissionResponse submission = submissionService.getSubmissionById(id);
        if (submission == null || submission.getFilePath() == null) {
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, "No file attached to this submission");
        }
        if (session.getAttribute("userRole") == Role.STUDENT
                && !submission.getStudentId().equals(session.getAttribute("userId"))) {
            throw new ResponseStatusException(HttpStatus.FORBIDDEN, "You are not allowed to do this");
        }

        Resource file = fileStorageService.load(submission.getFilePath());
        if (file == null) {
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, "File not found on the server");
        }

        // always download it, never show it in the browser (so an uploaded .html can't run)
        String disposition = ContentDisposition.attachment()
                .filename(submission.getFileName(), StandardCharsets.UTF_8).build().toString();
        return ResponseEntity.ok()
                .header(HttpHeaders.CONTENT_DISPOSITION, disposition)
                .header("X-Content-Type-Options", "nosniff")
                .contentType(MediaType.APPLICATION_OCTET_STREAM)
                .body(file);
    }

    @GetMapping("/{id}")
    public SubmissionResponse getSubmissionById(@PathVariable Long id) {
        return submissionService.getSubmissionById(id);
    }

    @GetMapping
    public List<SubmissionResponse> getAllSubmissions() {
        return submissionService.getAllSubmissions();
    }

    @GetMapping("/student/{studentId}")
    public List<SubmissionResponse> getSubmissionsByStudent(@PathVariable Long studentId) {
        return submissionService.getSubmissionsByStudent(studentId);
    }

    @GetMapping("/assignment/{assignmentId}")
    public List<SubmissionResponse> getSubmissionsByAssignment(@PathVariable Long assignmentId) {
        return submissionService.getSubmissionsByAssignment(assignmentId);
    }

    @PutMapping("/{id}")
    public SubmissionResponse reviewSubmission(@PathVariable Long id,
                                               @RequestParam Integer marks,
                                               @RequestParam String feedback) {
        return submissionService.reviewSubmission(id, marks, feedback);
    }

    @DeleteMapping("/{id}")
    public String deleteSubmission(@PathVariable Long id) {
        submissionService.deleteSubmission(id);
        return "Submission Deleted Successfully";
    }
}
