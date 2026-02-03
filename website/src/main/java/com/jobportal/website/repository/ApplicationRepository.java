package com.jobportal.website.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.jobportal.website.model.Application;
import java.util.List;

public interface ApplicationRepository extends JpaRepository<Application, Long> {
    List<Application> findByUserId(Long userId);
    List<Application> findByJobId(Long jobId);
}
