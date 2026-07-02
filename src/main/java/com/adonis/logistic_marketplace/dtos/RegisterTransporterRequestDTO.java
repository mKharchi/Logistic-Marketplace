package com.adonis.logistic_marketplace.dtos;

import jakarta.validation.constraints.NotBlank;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@NoArgsConstructor
@AllArgsConstructor
@Data
public class RegisterTransporterRequestDTO {

    @NotBlank(message = "first name is mandatory")
    private String firstName;


    private  String commerceRegisterId;


    @NotBlank(message = "last name is mandatory")
    private String lastName;


}
