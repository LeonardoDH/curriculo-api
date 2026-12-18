package com.leonardodh.curriculo;

import com.leonardodh.curriculo.entity.Experience;
import com.leonardodh.curriculo.entity.Language;
import com.leonardodh.curriculo.entity.Profile;
import com.leonardodh.curriculo.entity.Project;
import com.leonardodh.curriculo.entity.Skill;
import com.leonardodh.curriculo.repository.ExperienceRepository;
import com.leonardodh.curriculo.repository.LanguageRepository;
import com.leonardodh.curriculo.repository.ProfileRepository;
import com.leonardodh.curriculo.repository.ProjectRepository;
import com.leonardodh.curriculo.repository.SkillRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

@Component
public class DataInitializer implements CommandLineRunner {

    private final ProfileRepository profileRepository;
    private final ExperienceRepository experienceRepository;
    private final SkillRepository skillRepository;
    private final ProjectRepository projectRepository;
    private final LanguageRepository languageRepository;

    public DataInitializer(ProfileRepository profileRepository,
                           ExperienceRepository experienceRepository,
                           SkillRepository skillRepository,
                           ProjectRepository projectRepository,
                           LanguageRepository languageRepository) {
        this.profileRepository = profileRepository;
        this.experienceRepository = experienceRepository;
        this.skillRepository = skillRepository;
        this.projectRepository = projectRepository;
        this.languageRepository = languageRepository;
    }

    @Override
    public void run(String... args) {
        insertProfile();
        insertExperiences();
        insertSkills();
        insertProjects();
        insertLanguages();
    }

    private void insertProfile() {
        if (profileRepository.count() == 0) {
            Profile profile = new Profile();
            profile.setName("Leonardo Dimas");
            profile.setTitle("Quality Assurance Engineer | QA Sênior | Engenheiro de Qualidade de Software");
            profile.setSummary("Profissional de QA Sênior com experiência desde 2021 em qualidade de software, automação de testes e engenharia de testes em educação, fintech, saúde e produtos digitais.");
            profile.setGithubUrl("https://github.com/LeonardoDH");
            profileRepository.save(profile);
        }
    }

    private void insertExperiences() {
        if (experienceRepository.count() == 0) {
            experienceRepository.save(experience("Cogna Educação", "Quality Assurance Engineer",
                    "mai/2026", "Atual",
                    "Atuação na squad de Testes Integrados em Scrum, validando fluxos ponta a ponta entre CRM, SAP, sistemas financeiros, web e mobile. Testes de API REST e GraphQL, análise Oracle SQL/PLSQL e BrowserStack."));

            experienceRepository.save(experience("CSP Tech", "Quality Assurance Engineer",
                    "mai/2025", "mar/2026",
                    "Execução de testes manuais e automatizados, validações por Postman e banco de dados em squads ágeis Scrum."));

            experienceRepository.save(experience("C6 Bank", "Quality Assurance Test Engineer",
                    "dez/2023", "jun/2025",
                    "Criação e execução de testes de backend, automação com Robot Framework, validação de APIs com Postman e Swagger e consultas em banco de dados Neo4j."));

            experienceRepository.save(experience("639App", "Analista de Qualidade (QA Sênior)",
                    "ago/2023", "mai/2025",
                    "Criação de casos de teste, automação web e mobile com Robot Framework e Appium, testes de performance com k6 e validação com MySQL."));

            experienceRepository.save(experience("Farmácias App", "Quality Assurance Engineer",
                    "jul/2022", "jan/2024",
                    "Testes funcionais, regressão, smoke, mobile e APIs. Automação com Robot Framework e Appium, performance com k6 e JMeter."));

            experienceRepository.save(experience("Kenner.io", "QA Júnior",
                    "mar/2021", "jul/2022",
                    "Testes manuais e automatizados em web e mobile, testes de API com Postman, acompanhamento de bugs em Scrum/Kanban."));
        }
    }

    private void insertSkills() {
        if (skillRepository.count() == 0) {
            String[][] skills = {
                    {"Playwright", "Automação de Testes"},
                    {"Cypress", "Automação de Testes"},
                    {"Robot Framework", "Automação de Testes"},
                    {"REST", "API"},
                    {"GraphQL", "API"},
                    {"Postman", "API"},
                    {"Swagger", "API"},
                    {"Git", "CI/CD e DevOps"},
                    {"GitHub Actions", "CI/CD e DevOps"},
                    {"Azure Pipelines", "CI/CD e DevOps"},
                    {"Docker", "CI/CD e DevOps"},
                    {"SQL", "Banco de Dados"},
                    {"Oracle SQL/PLSQL", "Banco de Dados"},
                    {"MySQL", "Banco de Dados"},
                    {"Jira", "Gestão"},
                    {"Azure DevOps", "Gestão"},
                    {"Trello", "Gestão"},
                    {"Java", "Linguagens de Programação"},
                    {"Python", "Linguagens de Programação"},
                    {"JavaScript", "Linguagens de Programação"},
                    {"Spring Boot", "Frameworks"}
            };

            for (String[] s : skills) {
                Skill skill = new Skill();
                skill.setName(s[0]);
                skill.setCategory(s[1]);
                skillRepository.save(skill);
            }
        }
    }

    private void insertProjects() {
        if (projectRepository.count() == 0) {
            Project project = new Project();
            project.setName("AI Agents for QA — OrangeHRM");
            project.setDescription("Estruturação de três agentes com Codex: exploração de jornadas e criação de issues; geração de testes Playwright e pull requests; reprodução de falhas e revisão de PRs. Identificação de dois bugs na aplicação testada.");
            project.setUrl("https://github.com/LeonardoDH/orangehrm-ai-audit");
            projectRepository.save(project);
        }
    }

    private void insertLanguages() {
        if (languageRepository.count() == 0) {
            Language pt = new Language();
            pt.setName("Português");
            pt.setLevel("Nativo");
            languageRepository.save(pt);

            Language en = new Language();
            en.setName("Inglês");
            en.setLevel("B1 — Intermediário");
            languageRepository.save(en);
        }
    }

    private Experience experience(String company, String role, String start, String end, String description) {
        Experience e = new Experience();
        e.setCompany(company);
        e.setRole(role);
        e.setStartDate(start);
        e.setEndDate(end);
        e.setDescription(description);
        return e;
    }
}
