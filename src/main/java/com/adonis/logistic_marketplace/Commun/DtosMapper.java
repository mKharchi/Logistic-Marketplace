package com.adonis.logistic_marketplace.Commun;

import com.adonis.logistic_marketplace.dtos.BidDTO;
import com.adonis.logistic_marketplace.dtos.CompanyDTO;
import com.adonis.logistic_marketplace.dtos.OfferDTO;
import com.adonis.logistic_marketplace.dtos.TransporterDTO;
import com.adonis.logistic_marketplace.entities.Bid;
import com.adonis.logistic_marketplace.entities.Company;
import com.adonis.logistic_marketplace.entities.Offer;
import com.adonis.logistic_marketplace.entities.Transporter;
import lombok.NoArgsConstructor;

import java.util.List;
@NoArgsConstructor
public class DtosMapper {
    public  OfferDTO offerToDtoMap(Offer offer){
        return new OfferDTO(
                offer.getId(),
                offer.getTitle() ,
                offer.getDescription() ,
                offer.getCompany().getCompanyName()
        );
    }

    public  CompanyDTO companyToDto(Company company){
        List<OfferDTO> offers =
                company.getOffers().stream().map(
                        this::offerToDtoMap
                ).toList();
        return new CompanyDTO(
                company.getCompanyName() , company.getRepresentativeName() ,offers
        );
    }
    public TransporterDTO transporterToDto(Transporter transporter){
        return new TransporterDTO(
                transporter.getFirstName(),
                transporter.getLastName()
        );
    }

    public BidDTO bidToDto(Bid bid){
        OfferDTO offer = this.offerToDtoMap(
                bid.getOffer()
        );
        TransporterDTO transporter = this.transporterToDto(
                bid.getTransporter()
        );
        return new BidDTO(
                bid.getId(),
                transporter,
                offer,
                bid.getContent()
        );
            }

}
