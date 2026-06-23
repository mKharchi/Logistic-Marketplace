package com.adonis.logistic_marketplace.authUser.TransportCompany;

import com.adonis.logistic_marketplace.authUser.Profile;
import jakarta.persistence.*;
import lombok.*;


@EqualsAndHashCode(callSuper = true)
@Entity
@AllArgsConstructor
@NoArgsConstructor
@Table(name = "companies")
@Data
@Builder
public class TransportCompany extends Profile {

    @Column(name = "name" , nullable = false)
    private String transportCompanyName;
    @Column(name = "commerceRegisterId")
    private  String commerceRegisterId;
    @Column(name = "representativeName" , nullable = false)
    private String representativeName;


}
