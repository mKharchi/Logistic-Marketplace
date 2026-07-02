package com.adonis.logistic_marketplace;


import com.adonis.logistic_marketplace.Commun.Response;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class GlobalController {
@GetMapping("/")
    public ResponseEntity<Response> getBackend() {
    return ResponseEntity.ok(
            Response.builder()
                    .status(200)
                    .message("Welcome to this spring boot project")
                    .build()
    );
}


}
