package com.adonis.logistic_marketplace.dtos;

import lombok.*;

import java.util.UUID;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
public class BidDTO {
    private UUID bidId;
    private TransporterDTO transporterDTO;
    private OfferDTO offerDTO;

    private String bidContent;

}
