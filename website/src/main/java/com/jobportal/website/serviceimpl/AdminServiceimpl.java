package com.jobportal.website.serviceimpl;

import com.jobportal.website.model.Job;
import com.jobportal.website.model.User;
import com.jobportal.website.repository.JobRepository;
import com.jobportal.website.repository.UserRepository;
import com.jobportal.website.service.AdminService;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class AdminServiceimpl implements AdminService {

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private JobRepository jobRepository;

    // 👥 Get all users
    @Override
    public List<User> getAllUsers() {
        return userRepository.findAll();
    }

    // 💼 Get all jobs
    @Override
    public List<Job> getAllJobs() {
        return jobRepository.findAll();
    }

    // ➕ Add job
    @Override
    public Job addJob(Job job) {
        return jobRepository.save(job);
    }

    // ✏️ Update job
    @Override
    public Job updateJob(Long id, Job updatedJob) {

        Job job = jobRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Job not found"));

        job.setTitle(updatedJob.getTitle());
        job.setDescription(updatedJob.getDescription());
        job.setCompany(updatedJob.getCompany());
        job.setLocation(updatedJob.getLocation());
        job.setSalary(updatedJob.getSalary());

        return jobRepository.save(job);
    }

    // ❌ Delete job
    @Override
    public void deleteJob(Long id) {
        jobRepository.deleteById(id);
    }
}