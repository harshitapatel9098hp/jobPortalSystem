package com.jobportal.website.service;

import java.util.List;

import com.jobportal.website.dto.JobRequest;
import com.jobportal.website.model.Job;

public interface JobService {

    Job addJob(JobRequest request);

    List<Job> getAllJobs();

    Job getJobById(Long id);

    void deleteJob(Long id);
}