package com.temp.applyflow.jobposting;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

import java.time.LocalDate;

public record JobPostingCreateRequest(
        @NotNull Long companyId,
        @NotBlank String title,
        String postingUrl,
        String rawContent,
        String requiredSkills,
        String preferredSkills,
        LocalDate deadlineAt
) {
}