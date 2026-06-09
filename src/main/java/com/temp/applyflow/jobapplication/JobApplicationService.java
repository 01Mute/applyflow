package com.temp.applyflow.jobapplication;

import com.temp.applyflow.company.Company;
import com.temp.applyflow.company.CompanyRepository;
import com.temp.applyflow.jobposting.JobPosting;
import com.temp.applyflow.jobposting.JobPostingRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDate;
import java.util.List;

@Service
@RequiredArgsConstructor
public class JobApplicationService {

    private final JobApplicationRepository jobApplicationRepository;
    private final CompanyRepository companyRepository;
    private final JobPostingRepository jobPostingRepository;

    public JobApplicationResponse createJobApplication(JobApplicationCreateRequest request) {
        Company company = companyRepository.findById(request.companyId())
                .orElseThrow(() -> new IllegalArgumentException("회사를 찾을 수 없습니다. id=" + request.companyId()));

        JobPosting jobPosting = jobPostingRepository.findById(request.jobPostingId())
                .orElseThrow(() -> new IllegalArgumentException("채용공고를 찾을 수 없습니다. id=" + request.jobPostingId()));

        LocalDate appliedAt = request.appliedAt() != null
                ? request.appliedAt()
                : LocalDate.now();

        ApplicationStatus status = request.status() != null
                ? request.status()
                : ApplicationStatus.APPLIED;

        JobApplication jobApplication = new JobApplication(
                company,
                jobPosting,
                appliedAt,
                status,
                request.memo()
        );

        JobApplication savedJobApplication = jobApplicationRepository.save(jobApplication);
        return JobApplicationResponse.from(savedJobApplication);
    }

    public List<JobApplicationResponse> getJobApplications() {
        return jobApplicationRepository.findAll()
                .stream()
                .map(JobApplicationResponse::from)
                .toList();
    }

    @Transactional
    public JobApplicationResponse updateStatus(Long id, ApplicationStatusUpdateRequest request) {
        JobApplication jobApplication = jobApplicationRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("지원내역을 찾을 수 없습니다. id=" + id));

        jobApplication.updateStatus(request.status());

        return JobApplicationResponse.from(jobApplication);
    }
}