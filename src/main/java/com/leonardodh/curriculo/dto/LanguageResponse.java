package com.leonardodh.curriculo.dto;

public class LanguageResponse {

    private Long id;
    private String name;
    private String level;

    public LanguageResponse(Long id, String name, String level) {
        this.id = id;
        this.name = name;
        this.level = level;
    }

    public Long getId() { return id; }
    public String getName() { return name; }
    public String getLevel() { return level; }
}
