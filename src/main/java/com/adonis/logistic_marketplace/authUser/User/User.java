package com.adonis.logistic_marketplace.authUser;


import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.UUID;

@Entity
@AllArgsConstructor
@NoArgsConstructor
@Table(name = "users")
@Data
@Builder
public class User {
    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    @Column(name = "user_id" , nullable = false , unique = true)
    private UUID id;
    @Column(name = "phoneNumber" , nullable = false , unique = true)
    private String phoneNumber;
    @Column(name = "passwordHashed" , nullable = false)
    private String password;
    @Enumerated(EnumType.STRING)
    @Column(name = "role" , nullable = false )
    private UserRole role;
}
