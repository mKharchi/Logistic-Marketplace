package com.adonis.logistic_marketplace.entities;


import jakarta.persistence.*;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.experimental.SuperBuilder;

import java.util.UUID;

@MappedSuperclass
@Data
@NoArgsConstructor
@SuperBuilder
public abstract class Profile {

    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private UUID id;


    @OneToOne(optional = false)
    @JoinColumn(name = "user_id" , referencedColumnName = "user_id", nullable = false)
    private User user;


}