package com.adonis.logistic_marketplace.dtos;

import jakarta.validation.constraints.NotBlank;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;


@NoArgsConstructor
@AllArgsConstructor
@Data
public class SubmitBidRequestDTO {
    @NotBlank
    private String content;
}
