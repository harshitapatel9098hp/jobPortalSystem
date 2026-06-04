package com.jobportal.website.dto;

import java.util.List;

import lombok.Data;

@Data
public class JobRequest {

    private String title;

    private String description;

    private String location;

    private double salary;

    private String company;

    private String experienceLevel;

    private String jobType;

    private String category;

    private List<String> skills;
}