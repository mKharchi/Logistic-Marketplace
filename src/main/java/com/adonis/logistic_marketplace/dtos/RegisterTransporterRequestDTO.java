package com.adonis.logistic_marketplace.dtos;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.UUID;

@NoArgsConstructor
@AllArgsConstructor
@Data
public class RegisterTransporterRequestDTO {

    @NotNull(message = "user id is mandatory")
    private UUID userId;
    @NotBlank(message = "first name is mandatory")
    private String firstName;
    private  String commerceRegisterId;
    @NotBlank(message = "last name is mandatory")
    private String lastName;
}
