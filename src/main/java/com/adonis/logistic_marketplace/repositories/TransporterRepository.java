package com.adonis.logistic_marketplace.repositories;

import com.adonis.logistic_marketplace.entities.Transporter;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.UUID;

public interface TransporterRepository extends JpaRepository<Transporter, UUID> {

}
