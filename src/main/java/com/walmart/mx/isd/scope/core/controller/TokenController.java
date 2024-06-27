package com.walmart.mx.isd.scope.core.controller;

import com.sun.istack.NotNull;
import com.walmart.mx.isd.scope.core.dto.RefreshTokenDTO;
import com.walmart.mx.isd.scope.core.services.TokenService;
import net.minidev.json.JSONObject;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.MediaType;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;

@RestController
@Validated
@RequestMapping("/api")
public class TokenController {

    @Value("${spring.security.oauth2.client.logout}")
    private String urlLogout;

    private final TokenService tokenService;

    public TokenController(TokenService tokenService) {
        this.tokenService = tokenService;
    }

    @GetMapping("/refresh-token")
    public RefreshTokenDTO refreshToken(@RequestParam String refreshToken) {
        try {
            RefreshTokenDTO newAccessToken = tokenService.refreshAccessToken(refreshToken);
            return newAccessToken;
        } catch (Exception e) {
            return null;
        }
    }

    @PostMapping(value = "/logout", consumes = MediaType.APPLICATION_FORM_URLENCODED_VALUE)
    public void logout(HttpServletRequest request, HttpServletResponse response,@RequestParam @NotNull String refreshToken)  throws IOException {
        tokenService.revokeToken(refreshToken);
        request.getSession().invalidate();
        String logoutUrl = urlLogout ;
        response.sendRedirect(logoutUrl);
    }
}

