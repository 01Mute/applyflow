package com.temp.applyflow.company;

import jakarta.validation.constraints.NotBlank;

public record CompanyCreateRequest(
        @NotBlank String name,
        String industry,
        String location,
        String homepageUrl
) {
}