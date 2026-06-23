package com.adonis.logistic_marketplace.authUser;


import jakarta.validation.constraints.NotBlank;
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
    @NotBlank(message = "please provide a user name")
    private String firstName;
    @NotBlank(message = "please provide a user name")
    private String lastName;
}
