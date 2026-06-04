package com.jobportal.website.model;

import java.time.LocalDateTime;

import jakarta.persistence.*;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Table(name = "applications")

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Application {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;


    /* APPLICANT USER */

    @ManyToOne
    @JoinColumn(name = "user_id")
    private User user;


    /* APPLIED JOB */

    @ManyToOne
    @JoinColumn(name = "job_id")
    private Job job;


    /* APPLICATION STATUS */

    private String status;


    /* APPLIED DATE */

    private LocalDateTime appliedAt;


    @PrePersist
    public void applyTime() {
        this.appliedAt = LocalDateTime.now();

        if (this.status == null) {
            this.status = "PENDING";
        }
    }
}