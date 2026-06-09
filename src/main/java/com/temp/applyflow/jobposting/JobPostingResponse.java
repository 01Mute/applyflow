package com.temp.applyflow.jobposting;

import java.time.LocalDate;
import java.time.LocalDateTime;

public record JobPostingResponse(
        Long id,
        Long companyId,
        String companyName,
        String title,
        String postingUrl,
        String rawContent,
        String requiredSkills,
        String preferredSkills,
        LocalDate deadlineAt,
        LocalDateTime createdAt
) {
    public static JobPostingResponse from(JobPosting jobPosting) {
        return new JobPostingResponse(
                jobPosting.getId(),
                jobPosting.getCompany().getId(),
                jobPosting.getCompany().getName(),
                jobPosting.getTitle(),
                jobPosting.getPostingUrl(),
                jobPosting.getRawContent(),
                jobPosting.getRequiredSkills(),
                jobPosting.getPreferredSkills(),
                jobPosting.getDeadlineAt(),
                jobPosting.getCreatedAt()
        );
    }
}