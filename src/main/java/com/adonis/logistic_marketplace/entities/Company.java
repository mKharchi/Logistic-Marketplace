package com.adonis.logistic_marketplace.entities;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.NoArgsConstructor;
import lombok.experimental.SuperBuilder;

import java.util.ArrayList;
import java.util.List;


@EqualsAndHashCode(callSuper = true)
@Entity
@AllArgsConstructor
@NoArgsConstructor
@Table(name = "companies")
@Data
@SuperBuilder
public class Company extends Profile {
    @Column(name = "name" , nullable = false)
    private String companyName;
    @Column(name = "commerceRegisterId")
    private  String commerceRegisterId;
    @Column(name = "representativeName" , nullable = false)
    private String representativeName;


    @OneToMany(mappedBy = "company", cascade = CascadeType.ALL, fetch = FetchType.LAZY)
    private List<Offer> offers = new ArrayList<>();
}
