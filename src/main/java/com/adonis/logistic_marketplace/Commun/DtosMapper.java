package com.adonis.logistic_marketplace.Commun;

import com.adonis.logistic_marketplace.dtos.CompanyDTO;
import com.adonis.logistic_marketplace.dtos.OfferDTO;
import com.adonis.logistic_marketplace.entities.Company;
import com.adonis.logistic_marketplace.entities.Offer;
import lombok.NoArgsConstructor;

import java.util.List;
@NoArgsConstructor
public class DtosMapper {
    public  OfferDTO offerToDtoMap(Offer offer){
        return new OfferDTO(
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

}
