package com.nucleus.authenticationservice.security;

import com.nucleus.authenticationservice.model.User;
import com.nucleus.authenticationservice.repository.UserRepository;
import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Component;
import org.springframework.web.filter.OncePerRequestFilter;

import java.io.IOException;
import java.util.Collections;
import java.util.Optional;

@Component
public class GatewayHeaderFilter extends OncePerRequestFilter {

    // 1. Inject the UserRepository
    private final UserRepository userRepository;

    public GatewayHeaderFilter(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    @Override
    protected void doFilterInternal(HttpServletRequest request, HttpServletResponse response, FilterChain filterChain)
            throws ServletException, IOException {
        
        // 2. Read the header passed by the Gateway
        String userEmail = request.getHeader("X-User-Email");

        if (userEmail != null && SecurityContextHolder.getContext().getAuthentication() == null) {
            // 3. Fetch the User from the database using the repository
            Optional<User> userOpt = userRepository.findByEmail(userEmail);

            if (userOpt.isPresent()) {
                User user = userOpt.get();
                
                // 4. Set the User entity as the principal (instead of a String)
                UsernamePasswordAuthenticationToken authToken = 
                        new UsernamePasswordAuthenticationToken(user, null, Collections.emptyList());
                SecurityContextHolder.getContext().setAuthentication(authToken);
            }
        }

        filterChain.doFilter(request, response);
    }
}