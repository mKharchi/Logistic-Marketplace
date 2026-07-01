package com.adonis.logistic_marketplace.dtos;


import com.adonis.logistic_marketplace.enums.UserRole;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@NoArgsConstructor
@AllArgsConstructor
@Data
public class RegisterUserRequestDTO {

    @NotBlank(message = "phone number is mandatory")
    private String phoneNumber;
    @NotBlank(message = "password is mandatory")
    private String password;
    @NotNull(message = "role is mandatory")
    private UserRole role;
}
