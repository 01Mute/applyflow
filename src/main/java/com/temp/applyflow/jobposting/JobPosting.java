package com.temp.applyflow.jobposting;

import com.temp.applyflow.company.Company;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;

import java.time.LocalDate;
import java.time.LocalDateTime;

@Entity
@Getter
@NoArgsConstructor
public class JobPosting {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String title;

    private String postingUrl;

    @Column(columnDefinition = "TEXT")
    private String rawContent;

    private String requiredSkills;

    private String preferredSkills;

    private LocalDate deadlineAt;

    private LocalDateTime createdAt;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "company_id")
    private Company company;

    public JobPosting(
            Company company,
            String title,
            String postingUrl,
            String rawContent,
            String requiredSkills,
            String preferredSkills,
            LocalDate deadlineAt
    ) {
        this.company = company;
        this.title = title;
        this.postingUrl = postingUrl;
        this.rawContent = rawContent;
        this.requiredSkills = requiredSkills;
        this.preferredSkills = preferredSkills;
        this.deadlineAt = deadlineAt;
        this.createdAt = LocalDateTime.now();
    }
}