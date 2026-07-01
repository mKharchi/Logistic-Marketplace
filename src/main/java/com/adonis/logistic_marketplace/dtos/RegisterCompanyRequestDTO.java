package com.adonis.logistic_marketplace.dtos;

import jakarta.validation.constraints.NotBlank;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@NoArgsConstructor
@AllArgsConstructor
@Data
public class RegisterCompanyRequestDTO {

    @NotBlank(message = "company name is mandatory")
    private String companyName;

    private  String commerceRegisterId;

    @NotBlank(message = "representative name is mandatory")
    private String representativeName;
}
