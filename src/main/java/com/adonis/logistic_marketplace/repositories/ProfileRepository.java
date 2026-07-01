package com.adonis.logistic_marketplace.repositories;

import com.adonis.logistic_marketplace.entities.Profile;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.UUID;

public interface ProfileRepository extends JpaRepository<Profile, UUID> {
     Profile findByUserId(UUID userId);
}
