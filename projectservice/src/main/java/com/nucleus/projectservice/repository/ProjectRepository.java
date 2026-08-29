package com.nucleus.projectservice.repository;

import com.nucleus.projectservice.model.*;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface ProjectRepository extends JpaRepository<Project, String> {
    List<Project> findByOwnerId(String ownerId);
}