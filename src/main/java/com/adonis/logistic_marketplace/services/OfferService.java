package com.adonis.logistic_marketplace.services;

import com.adonis.logistic_marketplace.Commun.DtosMapper;
import com.adonis.logistic_marketplace.Commun.Response;
import com.adonis.logistic_marketplace.dtos.CreateOfferRequestDTO;
import com.adonis.logistic_marketplace.entities.Company;
import com.adonis.logistic_marketplace.entities.Offer;
import com.adonis.logistic_marketplace.enums.OfferStatus;
import com.adonis.logistic_marketplace.exceptions.NotFoundException;
import com.adonis.logistic_marketplace.repositories.CompanyRepository;
import com.adonis.logistic_marketplace.repositories.OfferRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;

import java.util.HashMap;
import java.util.UUID;

@RequiredArgsConstructor
@Service
public class OfferService {
    private final OfferRepository offerRepository;
    private  final CompanyRepository companyRepository;

    private final DtosMapper dtosMapper;
    public  Response createAnOffer(
            CreateOfferRequestDTO request
    ) throws NotFoundException {


        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
        HashMap<String , String> credentials = (HashMap<String, String>) authentication.getCredentials();
        System.out.println("Credentials=> "+ credentials.toString());
        UUID companyId = UUID.fromString(
                credentials.get("profileId")
        );

        Company company = companyRepository.findById(companyId).orElseThrow(()-> new NotFoundException("Company not found"));
        System.out.println("company found: "+company.getCompanyName());
        Offer offerToSave = Offer.builder()
                .title(request.getTitle())
                .description(request.getDescription())
                .status(OfferStatus.ACTIVE)
                .company(company)
                .build();
        Offer saved = offerRepository.save(offerToSave);

        return Response.builder()
                .message("Offer Created Successfully")
                .status(201)
                .offer(dtosMapper.offerToDtoMap(saved))
                .build();
    }

    public Response getActiveOffers(){
        return Response.builder()
                        .activeOffers(offerRepository.findByStatus(OfferStatus.ACTIVE).stream().map(dtosMapper::offerToDtoMap).toList())
                .status(200)
                .build()
        ;
    }

    public Response getClosedOffers(){
        return Response.builder()
                .closedOffers(offerRepository.findByStatus(OfferStatus.CLOSED).stream().map(dtosMapper::offerToDtoMap).toList())
                .status(200)
                .build();
    }

    public Response getOffersFromCompany(){
        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
        HashMap<String , String> credentials = (HashMap<String, String>) authentication.getCredentials();
        UUID companyId = UUID.fromString(
                credentials.get("profileId")
        );



        return Response.builder()
                .offers(offerRepository.findByCompanyId(companyId).stream().map(dtosMapper::offerToDtoMap).toList())
                .status(200)
                .build();
    }


    public Response closeOffer( UUID offerId) {
        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
        HashMap<String , String> credentials = (HashMap<String, String>) authentication.getCredentials();
        System.out.println("Credentials=> "+ credentials.toString());
        UUID companyId = UUID.fromString(
                credentials.get("profileId")
        );


        Offer offerToClose = offerRepository.findById(offerId).orElseThrow(()-> new NotFoundException("Offer not found"));
        System.out.println("Company Id->   "+companyId.toString());
        Company company = companyRepository.findById(offerToClose.getCompany().getId()).orElseThrow(()-> new NotFoundException("company not found") );
        System.out.println("Company Id->   "+company.getId());



        if (!offerToClose.getCompany().getId().equals(companyId)){
            return Response.builder()
                    .status(403)
                    .message("You cannot close an offer you didn't created")
                    .build();
        }

        if (offerToClose.getStatus().equals(OfferStatus.ACTIVE)){
            offerToClose.setStatus(OfferStatus.CLOSED);
            offerRepository.save(offerToClose);
            return Response.builder()
                    .status(200)
                    .message("Offer closed successfully")
                    .offer(dtosMapper.offerToDtoMap(offerToClose))
                    .build();
        }else {
            return Response.builder()
                    .status(400)
                    .message("Offer already closed")
                    .build();

        }




    }
}
