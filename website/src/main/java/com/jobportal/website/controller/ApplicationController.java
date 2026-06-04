package com.jobportal.website.controller;

import java.util.List;

import org.springframework.http.ResponseEntity;

import org.springframework.web.bind.annotation.*;

import com.jobportal.website.model.Application;
import com.jobportal.website.service.ApplicationService;

import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/api/applications")

@RequiredArgsConstructor
public class ApplicationController {

    private final ApplicationService applicationService;


    /* APPLY JOB */

    @PostMapping("/apply")
    public ResponseEntity<Application> applyJob(

            @RequestParam Long userId,

            @RequestParam Long jobId) {

        return ResponseEntity.ok(
                applicationService.applyJob(userId, jobId)
        );
    }


    /* GET USER APPLICATIONS */

    @GetMapping("/user/{userId}")
    public ResponseEntity<List<Application>>
    getApplicationsByUser(
            @PathVariable Long userId) {

        return ResponseEntity.ok(
                applicationService
                        .getApplicationsByUser(userId)
        );
    }


    /* GET JOB APPLICATIONS */

    @GetMapping("/job/{jobId}")
    public ResponseEntity<List<Application>>
    getApplicationsByJob(
            @PathVariable Long jobId) {

        return ResponseEntity.ok(
                applicationService
                        .getApplicationsByJob(jobId)
        );
    }
}