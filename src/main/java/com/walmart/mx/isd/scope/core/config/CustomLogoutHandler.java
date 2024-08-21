package com.walmart.mx.isd.scope.core.config;

import com.walmart.mx.isd.scope.core.services.TokenService;
import lombok.SneakyThrows;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.security.core.Authentication;
import org.springframework.security.web.authentication.logout.LogoutHandler;
import org.springframework.stereotype.Service;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

@Service
public class CustomLogoutHandler implements LogoutHandler {

    @Value("${spring.security.oauth2.client.logout}")
    private String urlLogout;

    private final TokenService tokenService;

    public CustomLogoutHandler(TokenService tokenService) {
        this.tokenService = tokenService;
    }

    @SneakyThrows
    @Override
    public void logout(HttpServletRequest request, HttpServletResponse response, Authentication authentication) {
        // Custom logic after successful logout
        tokenService.revokeToken();
        request.logout();
        request.getSession().invalidate();
        String logoutUrl = urlLogout ;
        response.sendRedirect(logoutUrl);
    }
}
