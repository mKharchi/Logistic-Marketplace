package com.adonis.logistic_marketplace.Security;


import com.adonis.logistic_marketplace.Commun.JwtUtils;
import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import lombok.RequiredArgsConstructor;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Component;
import org.springframework.web.filter.OncePerRequestFilter;

import java.io.IOException;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.UUID;

@RequiredArgsConstructor
@Component
public class JwtAuthFilter extends OncePerRequestFilter {
    private final JwtUtils jwtUtils;


    @Override
    protected void doFilterInternal(HttpServletRequest request, HttpServletResponse response, FilterChain filterChain) throws ServletException, IOException {
        String authHeader = request.getHeader("Authorization");
        if (authHeader != null && authHeader.startsWith("Bearer ")) {


            String token = authHeader.substring(7);
            System.out.println("Token valid ");

            if (!jwtUtils.isTokenExpired(token)) {
                String phone = jwtUtils.getPhoneFromToken(token);
                String role = jwtUtils.getRoleFromToken(token);
                UUID profileId = jwtUtils.getProfileIdFromToken(token);
                UUID userId = jwtUtils.getUserIdFromToken(token);


                Map<String, String> credentials = new HashMap<>();
                credentials.put("role" , role);
                credentials.put("profileId" , profileId != null ? profileId.toString() : "");
                credentials.put("userId" , userId.toString());


                List<SimpleGrantedAuthority> authorities =
                        List.of(new SimpleGrantedAuthority(role));



                UsernamePasswordAuthenticationToken authentication =
                        new UsernamePasswordAuthenticationToken(phone, credentials, authorities);

                // Set user authentication state globally for this request thread
                SecurityContextHolder.getContext().setAuthentication(authentication);

            }

        }
        filterChain.doFilter(request, response);
    }
}