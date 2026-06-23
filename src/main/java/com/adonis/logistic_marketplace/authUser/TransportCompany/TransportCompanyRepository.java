package com.adonis.logistic_marketplace.authUser.Company;

import org.springframework.data.jpa.repository.JpaRepository;

import java.util.UUID;

public interface TransportCompanyRepository extends JpaRepository<Company , UUID> {

}
