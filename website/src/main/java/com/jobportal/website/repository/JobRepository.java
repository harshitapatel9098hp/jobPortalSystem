package com.jobportal.website.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.jobportal.website.model.Job;

@Repository
public interface JobRepository extends JpaRepository<Job, Long> {

    List<Job> findByLocation(String location);

    List<Job> findByCompany(String company);

    List<Job> findByTitleContainingIgnoreCase(String keyword);

    List<Job> findByCategory(String category);

    List<Job> findByActiveTrue();
}