package com.adonis.logistic_marketplace.dtos;

import jakarta.annotation.Nullable;

import java.util.UUID;

public record OfferDTO(UUID offerId, String title, String description , @Nullable String companyName) {
}
