package com.jobportal.website.serviceimpl;

import java.util.List;

import org.springframework.stereotype.Service;

import com.jobportal.website.exception.DuplicateResourceException;
import com.jobportal.website.exception.ResourceNotFoundException;

import com.jobportal.website.model.Application;
import com.jobportal.website.model.Job;
import com.jobportal.website.model.User;

import com.jobportal.website.repository.ApplicationRepository;
import com.jobportal.website.repository.JobRepository;
import com.jobportal.website.repository.UserRepository;

import com.jobportal.website.service.ApplicationService;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class ApplicationServiceimpl
        implements ApplicationService {

    private final ApplicationRepository applicationRepository;

    private final UserRepository userRepository;

    private final JobRepository jobRepository;


    /* APPLY JOB */

    @Override
    public Application applyJob(
            Long userId,
            Long jobId) {

        User user = userRepository.findById(userId)

                .orElseThrow(() ->
                        new ResourceNotFoundException(
                                "User not found"
                        ));

        Job job = jobRepository.findById(jobId)

                .orElseThrow(() ->
                        new ResourceNotFoundException(
                                "Job not found"
                        ));


        boolean alreadyApplied =

                applicationRepository
                        .existsByUser_IdAndJob_Id(
                                userId,
                                jobId
                        );

        if (alreadyApplied) {

            throw new DuplicateResourceException(
                    "You already applied for this job"
            );
        }


        Application application =
                Application.builder()

                        .user(user)

                        .job(job)

                        .status("PENDING")

                        .build();

        return applicationRepository.save(application);
    }


    /* GET USER APPLICATIONS */

    @Override
    public List<Application> getApplicationsByUser(
            Long userId) {

        return applicationRepository
                .findByUser_Id(userId);
    }


    /* GET JOB APPLICATIONS */

    @Override
    public List<Application> getApplicationsByJob(
            Long jobId) {

        return applicationRepository
                .findByJob_Id(jobId);
    }
}