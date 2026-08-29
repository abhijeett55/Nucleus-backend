package com.nucleus.projectservice.controller;

import com.nucleus.projectservice.dto.CreateProjectRequest;
import com.nucleus.projectservice.dto.CreateProjectResponse;
import com.nucleus.projectservice.dto.ProjectDto;
import com.nucleus.projectservice.service.ProjectService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/projects")
@RequiredArgsConstructor
public class ProjectController {

    private final ProjectService projectService;

    @PostMapping
    public CreateProjectResponse create(
        @Valid @RequestBody CreateProjectRequest request,
        @RequestHeader(value = "X-User-Id", defaultValue = "anonymous") String ownerId
    ) {
        return projectService.createFromTemplate(request, ownerId);
    }

    @GetMapping("/{id}")
    public ProjectDto getById(@PathVariable String id) {
        return projectService.getById(id);
    }

    @GetMapping
    public List<ProjectDto> getByOwner(
        @RequestHeader(value = "X-User-Id", defaultValue = "anonymous") String ownerId
    ) {
        return projectService.getByOwner(ownerId);
    }
}