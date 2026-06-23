package com.adonis.logistic_marketplace.authUser.TransportCompany;

import jakarta.validation.constraints.NotBlank;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.UUID;

@NoArgsConstructor
@AllArgsConstructor
@Data
public class RegisterTransportCompanyRequestDTO {

    @NotBlank(message = "user id is mandatory")
    private UUID userId;
    @NotBlank(message = "company name is mandatory")
    private String transportCompanyName;
    @NotBlank(message = "commerce register is mandatory")
    private  String commerceRegisterId;
    @NotBlank(message = "representative name is mandatory")
    private String representativeName;
}
