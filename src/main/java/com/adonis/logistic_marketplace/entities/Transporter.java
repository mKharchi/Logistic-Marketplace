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


}
