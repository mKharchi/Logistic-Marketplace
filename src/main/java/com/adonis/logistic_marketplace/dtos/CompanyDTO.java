package com.adonis.logistic_marketplace.dtos;

import java.util.List;

public record CompanyDTO(String companyName , String representativeName , List<OfferDTO> offers) {
}
