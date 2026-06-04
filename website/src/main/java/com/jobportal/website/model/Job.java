package com.jobportal.website.model;

import java.time.LocalDateTime;
import java.util.List;

import jakarta.persistence.*;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Table(name = "jobs")

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Job {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;


    @Column(nullable = false)
    private String title;


    @Column(length = 5000)
    private String description;


    @Column(nullable = false)
    private String location;


    private double salary;


    @Column(nullable = false)
    private String company;


    private String companyLogo;


    private String experienceLevel;


    private String jobType;
    

    private String category;


    @ElementCollection
    private List<String> skills;


    private boolean active = true;


    private LocalDateTime createdAt;


    @ManyToOne
    @JoinColumn(name = "posted_by")
    private User postedBy;


    @PrePersist
    public void createdTime() {
        this.createdAt = LocalDateTime.now();
    }
}