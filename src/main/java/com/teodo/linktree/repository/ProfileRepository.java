package com.teodo.linktree.repository;

import com.teodo.linktree.model.UserProfile;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ProfileRepository extends JpaRepository<UserProfile, Long> {
    UserProfile findByUsername(String username);
}