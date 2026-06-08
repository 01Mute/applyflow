package com.temp.applyflow.company;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Entity
@Getter
@NoArgsConstructor
public class Company {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String name;
    private String industry;
    private String location;
    private String homepageUrl;

    private LocalDateTime createdAt;

    public Company(String name, String industry, String location, String homepageUrl) {
        this.name = name;
        this.industry = industry;
        this.location = location;
        this.homepageUrl = homepageUrl;
        this.createdAt = LocalDateTime.now();
    }
}