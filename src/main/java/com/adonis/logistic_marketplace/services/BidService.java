package com.adonis.logistic_marketplace.services;

import com.adonis.logistic_marketplace.Commun.DtosMapper;
import com.adonis.logistic_marketplace.Commun.Response;
import com.adonis.logistic_marketplace.dtos.SubmitBidRequestDTO;
import com.adonis.logistic_marketplace.entities.Bid;
import com.adonis.logistic_marketplace.entities.Offer;
import com.adonis.logistic_marketplace.entities.Transporter;
import com.adonis.logistic_marketplace.exceptions.NotFoundException;
import com.adonis.logistic_marketplace.repositories.BidRepository;
import com.adonis.logistic_marketplace.repositories.OfferRepository;
import com.adonis.logistic_marketplace.repositories.TransporterRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;

import java.util.HashMap;
import java.util.UUID;

@RequiredArgsConstructor
@Service
public class BidService {

    private final BidRepository bidRepository;
    private final OfferRepository offerRepository;
    private final TransporterRepository transporterRepository;
    private final DtosMapper dtosMapper;


    public Response getBidsOfOffer(
            UUID offerId
    ){
        return Response.builder().bids(bidRepository.findByOfferId(offerId).stream().map(dtosMapper::bidToDto).toList()).build();
    }

    public Response getBidsOfTransporter(){
        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
        HashMap<String , String> credentials = (HashMap<String, String>)authentication.getCredentials();
        UUID transporterId = UUID.fromString(
                credentials.get("profileId")
        );

        return Response.builder().bids(bidRepository.findByTransporterId(transporterId).stream().map(dtosMapper::bidToDto).toList()).build();
    }



    public Response submitBid(
            UUID offerId,
            SubmitBidRequestDTO request

    ){

        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
        HashMap<String , String> credentials = (HashMap<String, String>)authentication.getCredentials();
        UUID transporterId = UUID.fromString(
                credentials.get("profileId")
        );

        Offer offer = offerRepository.findById(offerId).orElseThrow(()-> new NotFoundException("Offer not found"));
        Transporter transporter = transporterRepository.findById(transporterId).orElseThrow(()-> new NotFoundException(" The transporter wasn't found"));

        Bid bidToSave = Bid.builder()
                .content(request.getContent())
                .offer(offer)
                .transporter(transporter)
                .build();

        Bid saved = bidRepository.save(bidToSave);
        return Response.builder()
                .status(201)
                .message("Your bid was successfully submitted.")
                .build();
    }



}
