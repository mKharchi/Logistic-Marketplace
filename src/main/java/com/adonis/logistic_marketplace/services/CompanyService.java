package com.adonis.logistic_marketplace.services;

import com.adonis.logistic_marketplace.Commun.JwtUtils;
import com.adonis.logistic_marketplace.Commun.Response;
import com.adonis.logistic_marketplace.dtos.RegisterCompanyRequestDTO;
import com.adonis.logistic_marketplace.entities.Company;
import com.adonis.logistic_marketplace.entities.User;
import com.adonis.logistic_marketplace.enums.UserRole;
import com.adonis.logistic_marketplace.repositories.CompanyRepository;
import com.adonis.logistic_marketplace.repositories.UserRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;

@RequiredArgsConstructor
@Slf4j
@Service
public class CompanyService {
    private final CompanyRepository companyRepository;
    private final UserRepository userRepository;
    private final JwtUtils jwtUtils;
    public Response registerCompany(RegisterCompanyRequestDTO request){

        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();

        System.out.println(authentication.toString());
        String phone = authentication.getName();


        User user = userRepository.findByPhoneNumber(phone);
        if (null == user){
            return Response.builder()
                    .status(500)
                    .message("The user wasn't created")
                    .build();
        }
        if (!user.getRole().equals(UserRole.COMPANY)){
            return Response.builder()
                    .status(500)
                    .message("The userId provided doesn't correspond to a company user")
                    .build();

        }

        Company companyToSave = Company.builder()
                                .companyName(request.getCompanyName())
                                .representativeName(request.getRepresentativeName())
                                .commerceRegisterId(request.getCommerceRegisterId())
                                .user(user)
                                .build();


        Company saved = companyRepository.save(companyToSave);
        System.out.println("token credentials: "+
                "\nuserId: "+ user.getId()+
                "\nphone: "+ user.getPhoneNumber()+
                "\nrole: "+ user.getRole().toString() +
                "\nprofileId: "+ saved.getId()
        );
        String token = jwtUtils.generateToken(
                user.getId(),
                user.getPhoneNumber(),
                user.getRole().toString(),
                saved.getId()
        );
        return Response.builder()
                .status(201)
                .token(token)
                .message("company created successfully")
                .build();


    }

}
