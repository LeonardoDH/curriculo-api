package com.leonardodh.curriculo.service;

import com.leonardodh.curriculo.dto.LanguageResponse;
import com.leonardodh.curriculo.repository.LanguageRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class LanguageService {

    private final LanguageRepository languageRepository;

    public LanguageService(LanguageRepository languageRepository) {
        this.languageRepository = languageRepository;
    }

    public List<LanguageResponse> findAll() {
        return languageRepository.findAll()
                .stream()
                .map(l -> new LanguageResponse(l.getId(), l.getName(), l.getLevel()))
                .toList();
    }
}
