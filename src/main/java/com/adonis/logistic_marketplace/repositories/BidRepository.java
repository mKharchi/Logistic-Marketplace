package com.adonis.logistic_marketplace.repositories;

import com.adonis.logistic_marketplace.entities.Bid;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.UUID;

public interface BidRepository extends JpaRepository<Bid, UUID> {
 public List<Bid> findByOfferId(UUID offerId);
 public List<Bid> findByTransporterId(UUID transporterId);
}
