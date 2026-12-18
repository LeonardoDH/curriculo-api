package com.leonardodh.curriculo.dto;

public class ExperienceResponse {

    private Long id;
    private String company;
    private String role;
    private String startDate;
    private String endDate;
    private String description;

    public ExperienceResponse(Long id, String company, String role, String startDate, String endDate, String description) {
        this.id = id;
        this.company = company;
        this.role = role;
        this.startDate = startDate;
        this.endDate = endDate;
        this.description = description;
    }

    public Long getId() { return id; }
    public String getCompany() { return company; }
    public String getRole() { return role; }
    public String getStartDate() { return startDate; }
    public String getEndDate() { return endDate; }
    public String getDescription() { return description; }
}
