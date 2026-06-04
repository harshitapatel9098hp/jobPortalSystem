package com.jobportal.website.serviceimpl;
import com.jobportal.website.model.Company;
import com.jobportal.website.repository.CompanyRepository;
import com.jobportal.website.service.CompanyService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class CompanyServiceimpl implements CompanyService {

    @Autowired
    private CompanyRepository companyRepository;

    @Override
    public Company createCompany(Company company) {
        return companyRepository.save(company);
    }

    @Override
    public List<Company> getAllCompanies() {
        return companyRepository.findAll();
    }

    @Override
    public Company getCompanyById(Long id) {
        return companyRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Company not found with id: " + id));
    }

    @Override
    public Company updateCompany(Long id, Company company) {
        Company existing = getCompanyById(id);

        existing.setName(company.getName());
        existing.setEmail(company.getEmail());
        existing.setLocation(company.getLocation());
        existing.setDescription(company.getDescription());

        return companyRepository.save(existing);
    }

    @Override
    public void deleteCompany(Long id) {
        Company existing = getCompanyById(id);
        companyRepository.delete(existing);
    }
}