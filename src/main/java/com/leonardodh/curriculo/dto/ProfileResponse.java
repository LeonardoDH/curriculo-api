package com.leonardodh.curriculo.dto;

public class ProfileResponse {

    private Long id;
    private String name;
    private String title;
    private String summary;
    private String githubUrl;

    public ProfileResponse(Long id, String name, String title, String summary, String githubUrl) {
        this.id = id;
        this.name = name;
        this.title = title;
        this.summary = summary;
        this.githubUrl = githubUrl;
    }

    public Long getId() { return id; }
    public String getName() { return name; }
    public String getTitle() { return title; }
    public String getSummary() { return summary; }
    public String getGithubUrl() { return githubUrl; }
}
