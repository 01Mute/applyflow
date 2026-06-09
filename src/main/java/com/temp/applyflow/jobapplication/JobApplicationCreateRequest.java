package com.temp.applyflow.jobapplication;

import jakarta.validation.constraints.NotNull;

import java.time.LocalDate;

public record JobApplicationCreateRequest(
        @NotNull Long companyId,
        @NotNull Long jobPostingId,
        LocalDate appliedAt,
        ApplicationStatus status,
        String memo
) {
}