package com.app.security;

import com.app.model.Role;
import com.app.model.User;
import com.app.repository.UserRepository;
import jakarta.servlet.http.*;
import lombok.RequiredArgsConstructor;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.oauth2.core.user.OAuth2User;
import org.springframework.security.web.authentication.SimpleUrlAuthenticationSuccessHandler;
import org.springframework.stereotype.Component;

import java.io.IOException;
import java.util.List;
import java.util.UUID;

/**
 * Handles successful Google OAuth2 login.
 * Finds or creates the user in the database, generates a JWT,
 * and redirects to the React frontend with the token.
 */
@Component
@RequiredArgsConstructor
public class OAuth2SuccessHandler extends SimpleUrlAuthenticationSuccessHandler {

    private final UserRepository userRepository;
    private final JwtService jwtService;

    @Override
    public void onAuthenticationSuccess(HttpServletRequest request,
                                        HttpServletResponse response,
                                        Authentication authentication) throws IOException {
        OAuth2User oAuth2User = (OAuth2User) authentication.getPrincipal();
        String email = oAuth2User.getAttribute("email");
        String name  = oAuth2User.getAttribute("name");

        // Find or register the OAuth2 user
        User user = userRepository.findByEmail(email).orElseGet(() -> {
            User newUser = User.builder()
                    .username(email.split("@")[0] + "_" + UUID.randomUUID().toString().substring(0, 4))
                    .email(email)
                    .fullName(name)
                    .password("OAUTH2_USER") // placeholder, not used for login
                    .role(Role.ROLE_USER)
                    .oauthUser(true)
                    .build();
            return userRepository.save(newUser);
        });

        // Wrap in UserDetails to generate JWT
        var userDetails = new org.springframework.security.core.userdetails.User(
                user.getUsername(),
                user.getPassword(),
                List.of(new SimpleGrantedAuthority(user.getRole().name()))
        );

        String token = jwtService.generateToken(userDetails);

        // Redirect React frontend with token in query params
        getRedirectStrategy().sendRedirect(request, response,
                "http://localhost:3000/oauth2/callback?token=" + token
                        + "&username=" + user.getUsername()
                        + "&role=" + user.getRole().name());
    }
}
