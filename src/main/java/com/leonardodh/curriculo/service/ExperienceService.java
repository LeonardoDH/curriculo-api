package com.leonardodh.curriculo.service;

import com.leonardodh.curriculo.dto.ExperienceResponse;
import com.leonardodh.curriculo.entity.Experience;
import com.leonardodh.curriculo.repository.ExperienceRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class ExperienceService {

    private final ExperienceRepository experienceRepository;

    public ExperienceService(ExperienceRepository experienceRepository) {
        this.experienceRepository = experienceRepository;
    }

    public List<ExperienceResponse> findAll() {
        return experienceRepository.findAll()
                .stream()
                .map(e -> new ExperienceResponse(
                        e.getId(),
                        e.getCompany(),
                        e.getRole(),
                        e.getStartDate(),
                        e.getEndDate(),
                        e.getDescription()
                ))
                .toList();
    }

    public Optional<ExperienceResponse> findById(Long id) {
        return experienceRepository.findById(id)
                .map(e -> new ExperienceResponse(
                        e.getId(),
                        e.getCompany(),
                        e.getRole(),
                        e.getStartDate(),
                        e.getEndDate(),
                        e.getDescription()
                ));
    }
}
