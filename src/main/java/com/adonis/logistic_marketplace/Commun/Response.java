package com.adonis.logistic_marketplace.Commun;

import com.adonis.logistic_marketplace.dtos.BidDTO;
import com.adonis.logistic_marketplace.dtos.OfferDTO;
import com.fasterxml.jackson.annotation.JsonInclude;
import lombok.Builder;
import lombok.Data;

import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

@Data
@Builder
@JsonInclude(JsonInclude.Include.NON_NULL)
public class Response {
    private int status;
    private String message;


    private String token;
    private String expirationDate;
    private UUID userId;

    private List<OfferDTO> activeOffers = new ArrayList<>();
    private List<OfferDTO> closedOffers = new ArrayList<>();
    private OfferDTO offer;
    private List<OfferDTO> offers = new ArrayList<>();
    private List<BidDTO> bids = new ArrayList<>();
}
