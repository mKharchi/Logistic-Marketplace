package com.adonis.logistic_marketplace.Commun;

import io.jsonwebtoken.Claims;
import io.jsonwebtoken.Jwts;
import jakarta.annotation.PostConstruct;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

import javax.crypto.SecretKey;
import javax.crypto.spec.SecretKeySpec;
import java.nio.charset.StandardCharsets;
import java.util.Date;
import java.util.UUID;
import java.util.function.Function;

@Service
@Slf4j
public class JwtUtils {

    private static final long EXPIRATION_TIME_IN_MILLISECONDS =
            1000L * 60 * 60 * 24;   // 24 hours

    private SecretKey key;

    @Value("${secretJwtString}")
    private String secretJWTString;
    @Value("${jwt.expiration}")
    private int jwtExpirationMs;
    @PostConstruct
    private void init() {
        byte[] keyBytes = secretJWTString.getBytes(StandardCharsets.UTF_8);
        this.key = new SecretKeySpec(keyBytes, "HmacSHA256");
    }

    public String generateToken(
            UUID userId,
            String phone,
            String role,
            UUID profileId
    )
    {
        return Jwts.builder()
                .subject(userId.toString())
                .claim("phone", phone)
                .claim("role", role)
                .claim("profileId",
                        profileId != null ? profileId.toString() : null)
                .issuedAt(new Date())
                .expiration(new Date(System.currentTimeMillis() + jwtExpirationMs))
                .signWith(key)
                .compact();
    }




    public UUID getUserIdFromToken(String token) {
        return UUID.fromString(
                extractClaims(token, Claims::getSubject)
        );
    }

    public String getPhoneFromToken(String token) {
        return extractClaims(token,
                claims -> claims.get("phone", String.class));
    }

    public String getRoleFromToken(String token) {
        return extractClaims(token,
                claims -> claims.get("role", String.class));
    }

    public UUID getProfileIdFromToken(String token) {

        String id = extractClaims(token,
                claims -> claims.get("profileId", String.class));

        return id == null ? null : UUID.fromString(id);
    }


    private <T>T extractClaims(String token , Function<Claims, T> claimsTFunction){
        return claimsTFunction.apply(Jwts.parser().verifyWith(key).build().parseSignedClaims(token).getPayload());
    }

    public boolean isTokenExpired(String token){
        return  extractClaims(token , Claims::getExpiration).before(new Date());
    }
}
