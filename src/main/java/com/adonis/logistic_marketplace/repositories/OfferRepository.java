package com.adonis.logistic_marketplace.repositories;

import com.adonis.logistic_marketplace.entities.Offer;
import com.adonis.logistic_marketplace.enums.OfferStatus;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.UUID;

public interface OfferRepository extends JpaRepository<Offer, UUID> {

    // 1. Matches the OfferStatus enum type and accepts pagination
    List<Offer> findByStatus(OfferStatus status);

    // 2. Traverses the 'company' relationship to match its 'id' property
    List<Offer> findByCompanyId(UUID companyId);
}
