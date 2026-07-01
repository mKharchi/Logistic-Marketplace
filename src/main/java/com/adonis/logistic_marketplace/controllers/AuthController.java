package com.adonis.logistic_marketplace.controllers;


import com.adonis.logistic_marketplace.Commun.Response;
import com.adonis.logistic_marketplace.dtos.*;
import com.adonis.logistic_marketplace.services.CompanyService;
import com.adonis.logistic_marketplace.services.TransportCompanyService;
import com.adonis.logistic_marketplace.services.TransporterService;
import com.adonis.logistic_marketplace.services.UserService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping(path="/api")
@RequiredArgsConstructor
public class AuthController {
    private final UserService userService;
    private  final CompanyService companyService;
    private  final TransportCompanyService transportCompanyService;
    private  final TransporterService transporterService;


    @PostMapping("/login")
    public ResponseEntity<Response> loginUser(
            @Valid @RequestBody LoginUserRequestDTO loginRequest    )
    {        return ResponseEntity.ok(userService.loginUser(loginRequest));
    }

    @PostMapping("/register")
    public ResponseEntity<Response> registerUser(
            @Valid @RequestBody RegisterUserRequestDTO requestDTO
            ){
        System.out.println("Controller reached");
        return ResponseEntity.ok(userService.registerUser(requestDTO));
    }

    @PostMapping("/register/company")
    public ResponseEntity<Response> registerCompany(
            @Valid @RequestBody RegisterCompanyRequestDTO requestDTO
    ){
        return ResponseEntity.ok(companyService.registerCompany(requestDTO));
    }


    @PostMapping("/register/transport-company")
    public ResponseEntity<Response> registerTransportCompany(
            @Valid @RequestBody RegisterTransportCompanyRequestDTO requestDTO
    ){
        return ResponseEntity.ok(transportCompanyService.registerCompany(requestDTO));
    }



    @PostMapping("/register/transporter")
    public ResponseEntity<Response> registerTransporter(
            @Valid @RequestBody RegisterTransporterRequestDTO requestDTO
    ){
        return ResponseEntity.ok(transporterService.registerTransporter(requestDTO));
    }





}
