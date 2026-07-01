package com.adonis.logistic_marketplace.repositories;

import com.adonis.logistic_marketplace.entities.TransportCompany;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.UUID;

public interface TransportCompanyRepository extends JpaRepository<TransportCompany, UUID> {

}
