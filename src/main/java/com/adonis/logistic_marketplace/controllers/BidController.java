package com.adonis.logistic_marketplace.controllers;

import com.adonis.logistic_marketplace.Commun.Response;
import com.adonis.logistic_marketplace.dtos.SubmitBidRequestDTO;
import com.adonis.logistic_marketplace.services.BidService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.UUID;

@RestController
@RequiredArgsConstructor
@RequestMapping(path = "/api/bids")
public class BidController {
    private final BidService bidService;

    @GetMapping(path = "/")
    public ResponseEntity<Response> getMyBids(
    ){
        return ResponseEntity.ok(
                bidService.getBidsOfTransporter()
        );
    }


    @GetMapping(path = "/{offerId}")
    public ResponseEntity<Response> getBidsOfOffer(
            @PathVariable UUID offerId
            ){
        return ResponseEntity.ok(
                bidService.getBidsOfOffer(offerId)
        );
    }

    @PostMapping(path = "/{offerId}")
    public  ResponseEntity<Response> submitBid(
            @PathVariable UUID offerId
            ,@RequestBody SubmitBidRequestDTO request
            ){

        return  ResponseEntity.ok(
                bidService.submitBid(offerId,request)
        );
    }


}
