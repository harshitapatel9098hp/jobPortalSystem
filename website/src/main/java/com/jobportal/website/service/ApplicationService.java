package com.jobportal.website.service;

import java.util.List;

import com.jobportal.website.model.Application;

public interface ApplicationService {

    Application applyJob(Long userId, Long jobId);

    List<Application> getApplicationsByUser(Long userId);

    List<Application> getApplicationsByJob(Long jobId);
}