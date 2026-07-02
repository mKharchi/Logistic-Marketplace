package com.adonis.logistic_marketplace.entities;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.UUID;

@Data
@Entity
@Table(name = "bids")
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class Bid {


    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private UUID id;

    @Column(name = "content" , nullable = false)
    private String content;


    @ManyToOne // Defines the 1:N relationship from the perspective of Bid
    @JoinColumn(name = "offer_id", nullable =false) // Creates the foreign key column
    private Offer offer;

    @ManyToOne
    @JoinColumn(name = "transporter_id" , nullable = false)
    private Transporter transporter;



}
