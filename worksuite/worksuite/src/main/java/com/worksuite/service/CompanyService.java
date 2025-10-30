package com.worksuite.service;

import com.worksuite.dto.request.CompanyRequest;
import com.worksuite.dto.response.CompanyResponse;
import com.worksuite.entity.Company;
import com.worksuite.exception.ResourceNotFoundException;
import com.worksuite.repository.CompanyRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
@Slf4j
public class CompanyService {

    private final CompanyRepository companyRepository;

    @Transactional
    public CompanyResponse createCompany(CompanyRequest request) {
        Company company = new Company();
        company.setCompanyName(request.getCompanyName());
        company.setCompanyEmail(request.getCompanyEmail());
        company.setCompanyPhone(request.getCompanyPhone());
        company.setWebsite(request.getWebsite());
        company.setAddress(request.getAddress());
        company.setCity(request.getCity());
        company.setState(request.getState());
        company.setCountry(request.getCountry());
        company.setPostalCode(request.getPostalCode());
        company.setTimezone(request.getTimezone() != null ? request.getTimezone() : "UTC");
        company.setCurrency(request.getCurrency() != null ? request.getCurrency() : "USD");
        company.setIsActive(true);

        Company savedCompany = companyRepository.save(company);
        log.info("Company created successfully: {}", savedCompany.getCompanyName());

        return mapToResponse(savedCompany);
    }

    @Transactional(readOnly = true)
    public CompanyResponse getCompanyById(Long id) {
        Company company = companyRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Company not found with id: " + id));
        return mapToResponse(company);
    }

    @Transactional(readOnly = true)
    public List<CompanyResponse> getAllCompanies() {
        return companyRepository.findAll().stream()
                .map(this::mapToResponse)
                .collect(Collectors.toList());
    }

    @Transactional
    public CompanyResponse updateCompany(Long id, CompanyRequest request) {
        Company company = companyRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Company not found with id: " + id));

        company.setCompanyName(request.getCompanyName());
        company.setCompanyEmail(request.getCompanyEmail());
        company.setCompanyPhone(request.getCompanyPhone());
        company.setWebsite(request.getWebsite());
        company.setAddress(request.getAddress());
        company.setCity(request.getCity());
        company.setState(request.getState());
        company.setCountry(request.getCountry());
        company.setPostalCode(request.getPostalCode());

        if (request.getTimezone() != null) {
            company.setTimezone(request.getTimezone());
        }
        if (request.getCurrency() != null) {
            company.setCurrency(request.getCurrency());
        }

        Company updatedCompany = companyRepository.save(company);
        log.info("Company updated successfully: {}", updatedCompany.getCompanyName());

        return mapToResponse(updatedCompany);
    }

    @Transactional
    public void deleteCompany(Long id) {
        Company company = companyRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Company not found with id: " + id));
        companyRepository.delete(company);
        log.info("Company deleted successfully: {}", company.getCompanyName());
    }

    private CompanyResponse mapToResponse(Company company) {
        CompanyResponse response = new CompanyResponse();
        response.setId(company.getId());
        response.setCompanyName(company.getCompanyName());
        response.setCompanyEmail(company.getCompanyEmail());
        response.setCompanyPhone(company.getCompanyPhone());
        response.setWebsite(company.getWebsite());
        response.setAddress(company.getAddress());
        response.setCity(company.getCity());
        response.setState(company.getState());
        response.setCountry(company.getCountry());
        response.setPostalCode(company.getPostalCode());
        response.setTimezone(company.getTimezone());
        response.setCurrency(company.getCurrency());
        response.setIsActive(company.getIsActive());
        response.setCreatedAt(company.getCreatedAt());
        return response;
    }
}