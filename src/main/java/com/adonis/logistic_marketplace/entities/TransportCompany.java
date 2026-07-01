package com.adonis.logistic_marketplace.entities;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.NoArgsConstructor;
import lombok.experimental.SuperBuilder;


@EqualsAndHashCode(callSuper = true)
@Entity
@AllArgsConstructor
@NoArgsConstructor
@Table(name = "companies")
@Data
@SuperBuilder
public class TransportCompany extends Profile {

    @Column(name = "name" , nullable = false)
    private String transportCompanyName;
    @Column(name = "commerceRegisterId")
    private  String commerceRegisterId;
    @Column(name = "representativeName" , nullable = false)
    private String representativeName;


}
