package com.jobportal.website.serviceimpl;

import java.util.List;

import org.springframework.stereotype.Service;

import com.jobportal.website.dto.JobRequest;

import com.jobportal.website.exception.ResourceNotFoundException;

import com.jobportal.website.model.Job;

import com.jobportal.website.repository.JobRepository;

import com.jobportal.website.service.JobService;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class JobServiceimpl implements JobService {

    private final JobRepository jobRepository;


    /* ADD JOB */

    @Override
    public Job addJob(JobRequest request) {

        Job job = Job.builder()

                .title(request.getTitle())

                .description(request.getDescription())

                .location(request.getLocation())

                .salary(request.getSalary())

                .company(request.getCompany())

                .experienceLevel(
                        request.getExperienceLevel()
                )

                .jobType(request.getJobType())

                .category(request.getCategory())

                .skills(request.getSkills())

                .active(true)

                .build();

        return jobRepository.save(job);
    }


    /* GET ALL JOBS */

    @Override
    public List<Job> getAllJobs() {

        return jobRepository.findAll();
    }


    /* GET JOB BY ID */

    @Override
    public Job getJobById(Long id) {

        return jobRepository.findById(id)

                .orElseThrow(() ->
                        new ResourceNotFoundException(
                                "Job not found"
                        ));
    }


    /* DELETE JOB */

    @Override
    public void deleteJob(Long id) {

        Job job = getJobById(id);

        jobRepository.delete(job);
    }
}