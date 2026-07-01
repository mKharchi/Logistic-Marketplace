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
public class RegisterTransportCompanyRequestDTO {

    @NotNull(message = "user id is mandatory")
    private UUID userId;
    @NotBlank(message = "company name is mandatory")
    private String transportCompanyName;
    private  String commerceRegisterId;
    @NotBlank(message = "representative name is mandatory")
    private String representativeName;
}
