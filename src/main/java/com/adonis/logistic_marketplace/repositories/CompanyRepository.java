package com.adonis.logistic_marketplace.repositories;

import com.adonis.logistic_marketplace.entities.Company;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.UUID;

public interface CompanyRepository extends JpaRepository<Company, UUID> {

}
