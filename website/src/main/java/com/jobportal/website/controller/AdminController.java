package com.jobportal.website.controller;

import com.jobportal.website.model.Job;
import com.jobportal.website.model.User;
import com.jobportal.website.service.AdminService;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/admin")
@CrossOrigin(origins = "*")
public class AdminController {

    @Autowired
    private AdminService adminService;

    // 👥 Get users
    @GetMapping("/users")
    public List<User> getUsers() {
        return adminService.getAllUsers();
    }

    // 💼 Get jobs
    @GetMapping("/jobs")
    public List<Job> getJobs() {
        return adminService.getAllJobs();
    }

    // ➕ Add job
    @PostMapping("/jobs")
    public Job addJob(@RequestBody Job job) {
        return adminService.addJob(job);
    }

    // ✏️ Update job
    @PutMapping("/jobs/{id}")
    public Job updateJob(@PathVariable Long id, @RequestBody Job job) {
        return adminService.updateJob(id, job);
    }

    // ❌ Delete job
    @DeleteMapping("/jobs/{id}")
    public String deleteJob(@PathVariable Long id) {
        adminService.deleteJob(id);
        return "Job deleted successfully";
    }
}