package com.adonis.logistic_marketplace.controllers;

import com.adonis.logistic_marketplace.Commun.Response;
import com.adonis.logistic_marketplace.dtos.CreateOfferRequestDTO;
import com.adonis.logistic_marketplace.services.OfferService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.UUID;

@RestController
@RequiredArgsConstructor
@RequestMapping(path = "/api/offers")
public class OfferController {
    private final OfferService offerService;

    /* --------------------------------------------------------------------  */
    @GetMapping("/")
    public ResponseEntity<Response> getAllOffers(){
        return ResponseEntity.ok(offerService.getActiveOffers());

    }
    /* --------------------------------------------------------------------  */

    @GetMapping("/company")
    public ResponseEntity<Response> getOffersByCompany(){
        return ResponseEntity.ok(offerService.getOffersFromCompany());

    }

    /* --------------------------------------------------------------------  */

    @GetMapping("/closed")
    public ResponseEntity<Response> getClosedOffers(){
        return ResponseEntity.ok(offerService.getClosedOffers());

    }

    /* --------------------------------------------------------------------  */

    @PostMapping("/create")
    public ResponseEntity<Response> createOffer(
            @RequestBody CreateOfferRequestDTO request
    ){
        return ResponseEntity.ok(offerService.createAnOffer(request));

    }

    /* --------------------------------------------------------------------  */

    @PutMapping("/close/{offerId}")
    public ResponseEntity<Response> closeOffer(
            @PathVariable UUID offerId
            )
    {
        return ResponseEntity.ok(
                offerService.closeOffer(offerId)
        );
    }
}
