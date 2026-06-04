package com.jobportal.website.controller;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;

import org.springframework.web.bind.annotation.*;

import com.jobportal.website.dto.JobRequest;
import com.jobportal.website.model.Job;
import com.jobportal.website.service.JobService;

import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/api/jobs")

@RequiredArgsConstructor
public class JobController {

    private final JobService jobService;


    /* CREATE JOB */

   @PostMapping
public ResponseEntity<Job> addJob(
        @RequestBody JobRequest request) {

    return new ResponseEntity<>(

            jobService.addJob(request),

            HttpStatus.CREATED
    );
}

    /* GET ALL JOBS */

    @GetMapping
    public ResponseEntity<List<Job>> getAllJobs() {

        return ResponseEntity.ok(
                jobService.getAllJobs()
        );
    }


    /* GET JOB BY ID */

    @GetMapping("/{id}")
    public ResponseEntity<Job> getJobById(
            @PathVariable Long id) {

        return ResponseEntity.ok(
                jobService.getJobById(id)
        );
    }


    /* DELETE JOB */

    @DeleteMapping("/{id}")
    public ResponseEntity<String> deleteJob(
            @PathVariable Long id) {

        jobService.deleteJob(id);

        return ResponseEntity.ok(
                "Job deleted successfully"
        );
    }
}