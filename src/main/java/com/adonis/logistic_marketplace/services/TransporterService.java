package com.adonis.logistic_marketplace.services;

import com.adonis.logistic_marketplace.Commun.JwtUtils;
import com.adonis.logistic_marketplace.Commun.Response;
import com.adonis.logistic_marketplace.dtos.RegisterTransporterRequestDTO;
import com.adonis.logistic_marketplace.entities.Transporter;
import com.adonis.logistic_marketplace.entities.User;
import com.adonis.logistic_marketplace.enums.UserRole;
import com.adonis.logistic_marketplace.repositories.TransporterRepository;
import com.adonis.logistic_marketplace.repositories.UserRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

@RequiredArgsConstructor
@Slf4j
@Service
public class TransporterService {
    private final TransporterRepository companyRepository;
    private final UserRepository userRepository;
    private  final JwtUtils jwtUtils;
    public Response registerTransporter(RegisterTransporterRequestDTO request){
        User user = userRepository.findUserById(request.getUserId());
        if (null == user){
            return Response.builder()
                    .status(500)
                    .message("The user wasn't created")
                    .build();
        }
        if (!user.getRole().equals(UserRole.INDEPENDENT_TRANSPORTER)){
            return Response.builder()
                    .status(500)
                    .message("The userId provided doesn't correspond to an independent transporter")
                    .build();

        }
        Transporter companyToSave = Transporter.builder()
                .firstName(request.getFirstName())
                .lastName(request.getLastName())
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
                .token(token)
                .message("Independent transporter created successfully")
                .build();


    }

}
