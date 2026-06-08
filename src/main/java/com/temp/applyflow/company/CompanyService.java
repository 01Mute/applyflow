package com.temp.applyflow.company;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class CompanyService {

    private final CompanyRepository companyRepository;

    public CompanyResponse createCompany(CompanyCreateRequest request) {
        Company company = new Company(
                request.name(),
                request.industry(),
                request.location(),
                request.homepageUrl()
        );

        Company savedCompany = companyRepository.save(company);
        return CompanyResponse.from(savedCompany);
    }

        public List<CompanyResponse> getCompanies() {
        return companyRepository.findAll()
                .stream()
                .map(CompanyResponse::from)
                .toList();
    }

    public CompanyResponse getCompany(Long id) {
        Company company = companyRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("회사를 찾을 수 없습니다. id=" + id));

        return CompanyResponse.from(company);
    }

    public void deleteCompany(Long id) {
        Company company = companyRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("회사를 찾을 수 없습니다. id=" + id));

        companyRepository.delete(company);
    }
}