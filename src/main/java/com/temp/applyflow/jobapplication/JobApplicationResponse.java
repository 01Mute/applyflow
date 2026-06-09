package com.temp.applyflow.jobapplication;

import java.time.LocalDate;
import java.time.LocalDateTime;

public record JobApplicationResponse(
        Long id,
        Long companyId,
        String companyName,
        Long jobPostingId,
        String jobPostingTitle,
        LocalDate appliedAt,
        ApplicationStatus status,
        String memo,
        LocalDateTime createdAt,
        LocalDateTime updatedAt
) {
    public static JobApplicationResponse from(JobApplication jobApplication) {
        return new JobApplicationResponse(
                jobApplication.getId(),
                jobApplication.getCompany().getId(),
                jobApplication.getCompany().getName(),
                jobApplication.getJobPosting().getId(),
                jobApplication.getJobPosting().getTitle(),
                jobApplication.getAppliedAt(),
                jobApplication.getStatus(),
                jobApplication.getMemo(),
                jobApplication.getCreatedAt(),
                jobApplication.getUpdatedAt()
        );
    }
}