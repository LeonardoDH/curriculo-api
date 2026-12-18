package com.leonardodh.curriculo.service;

import com.leonardodh.curriculo.dto.SkillResponse;
import com.leonardodh.curriculo.repository.SkillRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class SkillService {

    private final SkillRepository skillRepository;

    public SkillService(SkillRepository skillRepository) {
        this.skillRepository = skillRepository;
    }

    public List<SkillResponse> findAll() {
        return skillRepository.findAll()
                .stream()
                .map(s -> new SkillResponse(s.getId(), s.getName(), s.getCategory()))
                .toList();
    }

    public List<SkillResponse> findByCategory(String category) {
        return skillRepository.findByCategory(category)
                .stream()
                .map(s -> new SkillResponse(s.getId(), s.getName(), s.getCategory()))
                .toList();
    }

    public Optional<SkillResponse> findById(Long id) {
        return skillRepository.findById(id)
                .map(s -> new SkillResponse(s.getId(), s.getName(), s.getCategory()));
    }
}
