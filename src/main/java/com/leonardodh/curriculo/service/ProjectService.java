package com.leonardodh.curriculo.service;

import com.leonardodh.curriculo.dto.ProjectResponse;
import com.leonardodh.curriculo.repository.ProjectRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class ProjectService {

    private final ProjectRepository projectRepository;

    public ProjectService(ProjectRepository projectRepository) {
        this.projectRepository = projectRepository;
    }

    public List<ProjectResponse> findAll() {
        return projectRepository.findAll()
                .stream()
                .map(p -> new ProjectResponse(p.getId(), p.getName(), p.getDescription(), p.getUrl()))
                .toList();
    }

    public Optional<ProjectResponse> findById(Long id) {
        return projectRepository.findById(id)
                .map(p -> new ProjectResponse(p.getId(), p.getName(), p.getDescription(), p.getUrl()));
    }
}
