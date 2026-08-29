package com.nucleus.projectservice.service;

import com.nucleus.projectservice.dto.CreateProjectRequest;
import com.nucleus.projectservice.dto.CreateProjectResponse;
import com.nucleus.projectservice.dto.ProjectDto;
import com.nucleus.projectservice.model.Project;
import com.nucleus.projectservice.exception.ProjectNotFoundException;
import com.nucleus.projectservice.repository.ProjectRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.Instant;
import java.util.List;

@Service
@RequiredArgsConstructor
public class ProjectService {

    private final ProjectRepository projectRepository;

    public CreateProjectResponse createFromTemplate(CreateProjectRequest request, String ownerId) {
        Project entity = new Project();
        entity.setTemplateId(request.templateId());
        entity.setName(request.name());
        entity.setVisibility(request.visibility());
        entity.setFolder(request.folder());
        entity.setRuntime(request.runtime());
        entity.setVmSpec(request.vmSpec());
        entity.setOpenIn(request.openIn());
        entity.setOwnerId(ownerId);
        entity.setCreatedAt(Instant.now());

        Project saved = projectRepository.save(entity);
        return new CreateProjectResponse(saved.getId());
    }

    public ProjectDto getById(String id) {
        Project entity = projectRepository.findById(id)
            .orElseThrow(() -> new ProjectNotFoundException(id));
        return toDto(entity);
    }

    public List<ProjectDto> getByOwner(String ownerId) {
        return projectRepository.findByOwnerId(ownerId).stream()
            .map(this::toDto)
            .toList();
    }

    private ProjectDto toDto(Project e) {
        return new ProjectDto(
            e.getId(), e.getTemplateId(), e.getName(), e.getVisibility(),
            e.getFolder(), e.getRuntime(), e.getVmSpec(), e.getOpenIn(),
            e.getOwnerId(), e.getCreatedAt()
        );
    }
}