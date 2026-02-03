package com.jobportal.website.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.jobportal.website.model.Job;
import java.util.List;

public interface JobRepository extends JpaRepository<Job, Long> {
    List<Job> findByTitleContainingIgnoreCase(String title);
}
