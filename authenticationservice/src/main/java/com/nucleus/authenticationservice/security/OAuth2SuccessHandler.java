package com.nucleus.authenticationservice.security;


import com.nucleus.authenticationservice.model.*;
import com.nucleus.authenticationservice.repository.*;
import com.nucleus.authenticationservice.service.*;
import jakarta.servlet.http.*;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.security.core.Authentication;
import org.springframework.security.oauth2.client.authentication.OAuth2AuthenticationToken;
import org.springframework.security.oauth2.core.user.OAuth2User;
import org.springframework.security.web.authentication.AuthenticationSuccessHandler;
import org.springframework.stereotype.Component;
import java.io.IOException;

@Component
public class OAuth2SuccessHandler implements AuthenticationSuccessHandler {

    private final UserRepository userRepository;
    private final JwtService jwtService;

    @Value("${app.frontend-url}")
    private String frontendUrl;

    public OAuth2SuccessHandler(UserRepository userRepository, JwtService jwtService) {
        this.userRepository = userRepository;
        this.jwtService = jwtService;
    }

    @Override
    public void onAuthenticationSuccess(
            HttpServletRequest request,
            HttpServletResponse response,
            Authentication authentication
    ) throws IOException {

        OAuth2User oAuth2User = (OAuth2User) authentication.getPrincipal();
        OAuth2AuthenticationToken oauthToken = (OAuth2AuthenticationToken) authentication;
        String provider = oauthToken.getAuthorizedClientRegistrationId(); // "google" or "github"

        String email = extractEmail(oAuth2User, provider);
        String name = extractName(oAuth2User, provider);

        User.AuthProvider authProvider = provider.equals("google")
                ? User.AuthProvider.GOOGLE
                : User.AuthProvider.GITHUB;

        User user = userRepository.findByEmail(email)
                .orElseGet(() -> userRepository.save(
                        User.builder()
                                .email(email)
                                .name(name)
                                .provider(authProvider)
                                .build()
                ));

        String jwt = jwtService.generateToken(user);

        response.sendRedirect(frontendUrl + "/oauth-callback?token=" + jwt);
    }

    private String extractEmail(OAuth2User user, String provider) {
        String email = user.getAttribute("email");
        if (email == null && "github".equals(provider)) {
            // GitHub only returns email here if it's public on the user's profile.
            // A private-email GitHub account needs a follow-up call to
            // https://api.github.com/user/emails using the OAuth2AuthorizedClient's
            // access token — flag if you want this added, since it needs an
            // OAuth2AuthorizedClientService injected here too.
            String login = user.getAttribute("login");
            email = login + "@users.noreply.github.com"; // fallback placeholder, not a real inbox
        }
        return email;
    }

    private String extractName(OAuth2User user, String provider) {
        String name = user.getAttribute("name");
        if (name == null) {
            name = user.getAttribute("login"); // GitHub fallback
        }
        return name;
    }
}