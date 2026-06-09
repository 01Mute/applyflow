package com.temp.applyflow.jobapplication;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/applications")
@RequiredArgsConstructor
public class JobApplicationController {

    private final JobApplicationService jobApplicationService;

    @PostMapping
    public JobApplicationResponse createJobApplication(@RequestBody @Valid JobApplicationCreateRequest request) {
        return jobApplicationService.createJobApplication(request);
    }

    @GetMapping
    public List<JobApplicationResponse> getJobApplications() {
        return jobApplicationService.getJobApplications();
    }

    @PatchMapping("/{id}/status")
    public JobApplicationResponse updateStatus(
            @PathVariable Long id,
            @RequestBody @Valid ApplicationStatusUpdateRequest request
    ) {
        return jobApplicationService.updateStatus(id, request);
    }
}