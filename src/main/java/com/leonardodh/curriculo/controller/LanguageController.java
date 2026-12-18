package com.leonardodh.curriculo.controller;

import com.leonardodh.curriculo.dto.LanguageResponse;
import com.leonardodh.curriculo.service.LanguageService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/languages")
public class LanguageController {

    private final LanguageService languageService;

    public LanguageController(LanguageService languageService) {
        this.languageService = languageService;
    }

    @GetMapping
    public ResponseEntity<List<LanguageResponse>> findAll() {
        return ResponseEntity.ok(languageService.findAll());
    }
}
