package com.ShiMK.tickets.filters;

import com.ShiMK.tickets.domain.entities.UserInfo;
import com.ShiMK.tickets.repositories.UserRepository;

import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import lombok.RequiredArgsConstructor;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.oauth2.jwt.Jwt;
import org.springframework.stereotype.Component;
import org.springframework.web.filter.OncePerRequestFilter;

import java.io.IOException;
import java.util.UUID;


// Request → Spring security -> Filter → Check if user exists in DB → Create if missing → Continue to Controller

@Component
@RequiredArgsConstructor // create constructor automatically for all final fields or fields marked with @NonNull.
public class UserProvisioningFilter extends OncePerRequestFilter {

    private final UserRepository userRepository;

    @Override
    protected void doFilterInternal(
            HttpServletRequest request,
            HttpServletResponse response,
            FilterChain filterChain
    ) throws ServletException, IOException {

        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();

            if(authentication != null && authentication.isAuthenticated() && authentication.getPrincipal() instanceof Jwt jwt){

                UUID keycloakId = UUID.fromString(jwt.getSubject());

            if(!userRepository.existsById(keycloakId)){ // if keycloakId does not exist in database

                UserInfo user = new UserInfo();
                user.setId(keycloakId);
                user.setName(jwt.getClaims().get("preferred_username").toString());
                user.setEmail(jwt.getClaims().get("email").toString());
                userRepository.save(user); // save user to database
            }
        }

            filterChain.doFilter(request,response); //passes the request to the next filter (mandatory)

    }
}
