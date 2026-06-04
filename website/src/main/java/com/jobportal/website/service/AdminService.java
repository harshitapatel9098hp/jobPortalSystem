package com.jobportal.website.service;

import com.jobportal.website.model.Job;
import com.jobportal.website.model.User;


import java.util.List;

public interface AdminService {

    // 👥 Get all users
    List<User> getAllUsers();

    // 💼 Get all jobs
    List<Job> getAllJobs();

    // ➕ Add job
    Job addJob(Job job);

    // ✏️ Update job
    Job updateJob(Long id, Job job);

    // ❌ Delete job
    void deleteJob(Long id);
}