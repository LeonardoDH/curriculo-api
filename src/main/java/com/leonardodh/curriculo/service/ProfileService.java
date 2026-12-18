package com.leonardodh.curriculo.service;

import com.leonardodh.curriculo.dto.ProfileResponse;
import com.leonardodh.curriculo.entity.Profile;
import com.leonardodh.curriculo.repository.ProfileRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class ProfileService {

    private final ProfileRepository profileRepository;

    public ProfileService(ProfileRepository profileRepository) {
        this.profileRepository = profileRepository;
    }

    public List<ProfileResponse> findAll() {
        return profileRepository.findAll()
                .stream()
                .map(profile -> new ProfileResponse(
                        profile.getId(),
                        profile.getName(),
                        profile.getTitle(),
                        profile.getSummary(),
                        profile.getGithubUrl()
                ))
                .toList();
    }

    public Optional<ProfileResponse> findById(Long id) {
        return profileRepository.findById(id)
                .map(profile -> new ProfileResponse(
                        profile.getId(),
                        profile.getName(),
                        profile.getTitle(),
                        profile.getSummary(),
                        profile.getGithubUrl()
                ));
    }
}
