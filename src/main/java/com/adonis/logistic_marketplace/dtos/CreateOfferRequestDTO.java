package com.adonis.logistic_marketplace.dtos;

import jakarta.validation.constraints.NotBlank;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@NoArgsConstructor
@AllArgsConstructor
@Data
public class CreateOfferRequestDTO {



    @NotBlank()
    private String title;

    @NotBlank
    private String description;

}
