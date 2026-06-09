package com.temp.applyflow.jobposting;

import com.temp.applyflow.company.Company;
import com.temp.applyflow.company.CompanyRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class JobPostingService {

    private final JobPostingRepository jobPostingRepository;
    private final CompanyRepository companyRepository;

    public JobPostingResponse createJobPosting(JobPostingCreateRequest request) {
        Company company = companyRepository.findById(request.companyId())
                .orElseThrow(() -> new IllegalArgumentException("회사를 찾을 수 없습니다. id=" + request.companyId()));

        JobPosting jobPosting = new JobPosting(
                company,
                request.title(),
                request.postingUrl(),
                request.rawContent(),
                request.requiredSkills(),
                request.preferredSkills(),
                request.deadlineAt()
        );

        JobPosting savedJobPosting = jobPostingRepository.save(jobPosting);
        return JobPostingResponse.from(savedJobPosting);
    }

    public List<JobPostingResponse> getJobPostings() {
        return jobPostingRepository.findAll()
                .stream()
                .map(JobPostingResponse::from)
                .toList();
    }

    public JobPostingResponse getJobPosting(Long id) {
        JobPosting jobPosting = jobPostingRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("채용공고를 찾을 수 없습니다. id=" + id));

        return JobPostingResponse.from(jobPosting);
    }
}