package com.adonis.logistic_marketplace.aurh;


import com.adonis.logistic_marketplace.Commun.Response;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping(path="/api/auth")
@RequiredArgsConstructor
public class AuthController {
    private final UserService userService;

    @PostMapping("/register")
    public ResponseEntity<Response> registerUser(
            @Valid @RequestBody RegisterUserRequestDTO registerRequest

    )
    {        return ResponseEntity.ok(userService.registerUser(registerRequest));
    }


    @PostMapping("/login")
    public ResponseEntity<Response> loginUser(
            @Valid @RequestBody LoginUserRequestDTO loginRequest

    ){        return ResponseEntity.ok(userService.loginUser(loginRequest));
    }



}
