package com.leonardodh.curriculo.repository;

import com.leonardodh.curriculo.entity.Experience;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ExperienceRepository extends JpaRepository<Experience, Long> {
}
