package com.adonis.logistic_marketplace.dtos;

import jakarta.annotation.Nullable;

public record OfferDTO(String title, String description , @Nullable String companyName) {
}
