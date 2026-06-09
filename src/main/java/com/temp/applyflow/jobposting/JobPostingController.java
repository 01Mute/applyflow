package com.temp.applyflow.jobposting;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/job-postings")
@RequiredArgsConstructor
public class JobPostingController {

    private final JobPostingService jobPostingService;

    @PostMapping
    public JobPostingResponse createJobPosting(@RequestBody @Valid JobPostingCreateRequest request) {
        return jobPostingService.createJobPosting(request);
    }

    @GetMapping
    public List<JobPostingResponse> getJobPostings() {
        return jobPostingService.getJobPostings();
    }

    @GetMapping("/{id}")
    public JobPostingResponse getJobPosting(@PathVariable Long id) {
        return jobPostingService.getJobPosting(id);
    }
}