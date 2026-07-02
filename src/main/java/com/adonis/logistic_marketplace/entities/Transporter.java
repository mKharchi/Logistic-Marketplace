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
@Table(name = "transporters")
@Data
@SuperBuilder
public class Transporter extends Profile {

    @Column(name = "firstName" , nullable = false)
    private String firstName;
    @Column(name = "commerceRegisterId")
    private  String commerceRegisterId;
    @Column(name = "lastName" , nullable = false)
    private String lastName;


    @OneToMany(mappedBy = "transporter" , cascade = CascadeType.ALL , fetch = FetchType.LAZY)
    private List<Bid> bids = new ArrayList<>();

}
