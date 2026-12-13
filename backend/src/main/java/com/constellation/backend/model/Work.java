package com.constellation.backend.model;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDate;
import java.time.LocalDateTime;

@Entity
@Table(name = "works")
@Getter
@Setter
@NoArgsConstructor
public class Work {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne
    @JoinColumn(name = "user_id", nullable = false)
    private User user;

    @Column(nullable = false)
    private String title;

    @Column(columnDefinition = "TEXT")
    private String description;

    @Column(length = 500)
    private String coverUrl;

    @ManyToOne
    @JoinColumn(name = "type_work_id", nullable = false)
    private TypeWork typeWork;

    @Column(columnDefinition = "TEXT")
    private String note;

    private Integer currentProgress = 0;
    private Integer totalProgress;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false, length = 30)
    private PersonalStatus status = PersonalStatus.PLAN_TO_START;

    @Enumerated(EnumType.STRING)
    @Column(length = 30)
    private WorkStatus workStatus;

    private Double rating;
    private Boolean favorite = false;
    private Boolean isPrivate = false;

    private LocalDate startedAt;
    private LocalDate finishedAt;

    @Column(updatable = false)
    private LocalDateTime createdAt;

    private LocalDateTime updatedAt;

    @PrePersist
    protected void onCreate() {
        LocalDateTime now = LocalDateTime.now();
        this.createdAt = now;
        this.updatedAt = now;
    }

    @PreUpdate
    protected void onUpdate() {
        this.updatedAt = LocalDateTime.now();
    }
}