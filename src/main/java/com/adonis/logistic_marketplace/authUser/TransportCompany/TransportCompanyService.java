package com.adonis.logistic_marketplace.authUser.Company;

import com.adonis.logistic_marketplace.Commun.Response;
import com.adonis.logistic_marketplace.authUser.User.User;
import com.adonis.logistic_marketplace.authUser.User.UserRepository;
import com.adonis.logistic_marketplace.authUser.User.UserRole;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

@RequiredArgsConstructor
@Slf4j
@Service
public class TransportCompanyService {
    private final CompanyRepository companyRepository;
    private final UserRepository userRepository;
    public Response registerCompany(RegisterCompanyRequestDTO request){
        User user = userRepository.findUserById(request.getUserId());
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
                .build();
        companyRepository.save(companyToSave);
        return Response.builder()
                .status(201)
                .message("company created successfully")
                .build();


    }

}
