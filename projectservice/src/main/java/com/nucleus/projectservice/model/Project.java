package com.nucleus.projectservice.model;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.Instant;

@Entity
@Table(name = "projects")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class Project {

    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private String id;

    @Column(nullable = false)
    private String templateId;

    @Column(nullable = false)
    private String name;

    @Column(nullable = false)
    private String visibility;

    @Column(nullable = false)
    private String folder;

    @Column(nullable = false)
    private String runtime;

    @Column(nullable = false)
    private String vmSpec;

    @Column(nullable = false)
    private String openIn;

    @Column(nullable = false)
    private String ownerId;

    @Column(nullable = false)
    private Instant createdAt;
}