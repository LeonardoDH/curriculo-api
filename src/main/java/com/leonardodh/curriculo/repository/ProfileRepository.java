package com.leonardodh.curriculo.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.leonardodh.curriculo.entity.Profile;

public interface ProfileRepository extends JpaRepository<Profile, Long> {

}
