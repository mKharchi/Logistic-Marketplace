package com.adonis.logistic_marketplace.authUser;


import com.adonis.logistic_marketplace.Commun.JwtUtils;
import com.adonis.logistic_marketplace.Commun.Response;
import com.adonis.logistic_marketplace.authUser.User.User;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@RequiredArgsConstructor
@Slf4j
@Service
public class UserService {
    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;

    private final JwtUtils jwtUtils;
   /* public Response registerUser(RegisterUserRequestDTO request){

        User existingUser = userRepository.findByPhoneNumber(request.getPhoneNumber());

        if(null != existingUser)
        {
            return Response.builder()
                    .status(400)
                    .message("User with this phone number already exists")
                    .build();
        }
        User userToSave = User.builder()
                .firstName(request.getFirstName())
                .lastName(request.getLastName())
                .password(passwordEncoder.encode(request.getPassword()))
                .phoneNumber(request.getPhoneNumber())
                .build();

        userRepository.save(userToSave);
        String token  = jwtUtils.generateToken(userToSave.getPhoneNumber() , userToSave.getRole().toString());
        return Response.builder()
                .status(201)
                .message("The user was successfully created")
                .token(token)
                .build();
    }
*/


    public Response loginUser(LoginUserRequestDTO request){

        User userToLogin = userRepository.findByPhoneNumber(request.getPhoneNumber());
            if (null == userToLogin){
                return Response.builder()
                        .status(404)
                        .message("No User with this phone number found.")
                        .build();
            }



        if (!passwordEncoder.matches(request.getPassword(), userToLogin.getPassword())){
            return Response.builder()
                    .status(400)
                    .message("Incorrect password.")
                    .build();
        }
        String token  = jwtUtils.generateToken(userToLogin.getPhoneNumber() , userToLogin.getRole().toString());

        return Response.builder()
                .status(200)
                .message("Login successful!")
                .token(token)
                .build();


    }

}
