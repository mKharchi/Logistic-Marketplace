package com.adonis.logistic_marketplace.services;

import com.adonis.logistic_marketplace.Commun.JwtUtils;
import com.adonis.logistic_marketplace.Commun.Response;
import com.adonis.logistic_marketplace.dtos.RegisterTransportCompanyRequestDTO;
import com.adonis.logistic_marketplace.entities.TransportCompany;
import com.adonis.logistic_marketplace.entities.User;
import com.adonis.logistic_marketplace.enums.UserRole;
import com.adonis.logistic_marketplace.repositories.TransportCompanyRepository;
import com.adonis.logistic_marketplace.repositories.UserRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

@RequiredArgsConstructor
@Slf4j
@Service
public class TransportCompanyService {
    private final TransportCompanyRepository companyRepository;
    private final UserRepository userRepository;
    private final JwtUtils jwtUtils;
    public Response registerCompany(RegisterTransportCompanyRequestDTO request){
         User user = userRepository.findUserById(request.getUserId());
        if (null == user){
            return Response.builder()
                    .status(500)
                    .message("The user wasn't created")
                    .build();
        }
        if (!user.getRole().equals(UserRole.TRANSPORT_COMPANY)){
            return Response.builder()
                    .status(500)
                    .message("The userId provided doesn't correspond to a company user")
                    .build();

        }
        TransportCompany companyToSave = TransportCompany.builder()
                .transportCompanyName(request.getTransportCompanyName())
                .representativeName(request.getRepresentativeName())
                .commerceRegisterId(request.getCommerceRegisterId())
                .user(user)
                .build();
        String token = jwtUtils.generateToken(
                user.getId(),
                user.getPhoneNumber(),
                user.getRole().toString(),
                companyToSave.getId()
        );
        companyRepository.save(companyToSave);
        return Response.builder()
                .status(201)
                .message("company created successfully")
                .token(token)
                .build();


    }

}
