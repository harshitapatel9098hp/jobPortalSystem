package com.jobportal.website.repository;


import org.springframework.data.jpa.repository.JpaRepository;

import com.jobportal.website.model.Company;

public interface CompanyRepository extends JpaRepository<Company, Long> {
}