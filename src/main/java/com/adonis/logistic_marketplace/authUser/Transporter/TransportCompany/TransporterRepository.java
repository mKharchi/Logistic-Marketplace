package com.adonis.logistic_marketplace.authUser.TransportCompany;

import com.adonis.logistic_marketplace.authUser.Company.Company;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.UUID;

public interface TransportCompanyRepository extends JpaRepository<TransportCompany, UUID> {

}
