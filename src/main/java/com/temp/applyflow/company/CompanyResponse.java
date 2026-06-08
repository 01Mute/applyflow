package com.temp.applyflow.company;

import java.time.LocalDateTime;

public record CompanyResponse(
        Long id,
        String name,
        String industry,
        String location,
        String homepageUrl,
        LocalDateTime createdAt
) {
    public static CompanyResponse from(Company company) {
        return new CompanyResponse(
                company.getId(),
                company.getName(),
                company.getIndustry(),
                company.getLocation(),
                company.getHomepageUrl(),
                company.getCreatedAt()
        );
    }
}