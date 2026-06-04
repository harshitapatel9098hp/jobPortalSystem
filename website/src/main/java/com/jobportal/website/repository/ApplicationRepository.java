package com.jobportal.website.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.jobportal.website.model.Application;

@Repository
public interface ApplicationRepository extends JpaRepository<Application, Long> {

    List<Application> findByUser_Id(Long userId);

    List<Application> findByJob_Id(Long jobId);

    boolean existsByUser_IdAndJob_Id(Long userId, Long jobId);
}