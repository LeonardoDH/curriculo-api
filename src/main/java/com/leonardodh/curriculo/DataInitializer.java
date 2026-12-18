package com.leonardodh.curriculo;

import com.leonardodh.curriculo.entity.Profile;
import com.leonardodh.curriculo.repository.ProfileRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

@Component
public class DataInitializer implements CommandLineRunner {

    private final ProfileRepository profileRepository;

    public DataInitializer(ProfileRepository profileRepository) {
        this.profileRepository = profileRepository;
    }

    @Override
    public void run(String... args) {
        if (profileRepository.count() == 0) {
            Profile profile = new Profile();
            profile.setName("Leonardo Dimas");
            profile.setTitle("Quality Assurance Engineer | QA Sênior | Engenheiro de Qualidade de Software");
            profile.setSummary("Profissional de QA Sênior com experiência desde 2021 em qualidade de software, automação de testes e engenharia de testes em educação, fintech, saúde e produtos digitais.");
            profile.setGithubUrl("https://github.com/LeonardoDH");

            profileRepository.save(profile);
        }
    }
}
