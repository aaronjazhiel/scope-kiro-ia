package com.walmart.mx.isd.scope.core.services;

import com.nimbusds.oauth2.sdk.AuthorizationGrant;
import com.nimbusds.oauth2.sdk.ParseException;
import com.nimbusds.oauth2.sdk.RefreshTokenGrant;
import com.nimbusds.oauth2.sdk.TokenRequest;
import com.nimbusds.oauth2.sdk.auth.ClientAuthentication;
import com.nimbusds.oauth2.sdk.auth.ClientSecretBasic;
import com.nimbusds.oauth2.sdk.auth.Secret;
import com.nimbusds.oauth2.sdk.http.HTTPRequest;
import com.nimbusds.oauth2.sdk.http.HTTPResponse;
import com.nimbusds.oauth2.sdk.id.ClientID;
import com.nimbusds.oauth2.sdk.token.RefreshToken;
import com.walmart.mx.isd.scope.core.dto.RefreshTokenDTO;
import lombok.extern.slf4j.Slf4j;
import net.minidev.json.JSONObject;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.HttpEntity;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpMethod;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.oauth2.client.OAuth2AuthorizedClient;
import org.springframework.security.oauth2.client.OAuth2AuthorizedClientService;
import org.springframework.security.oauth2.client.authentication.OAuth2AuthenticationToken;
import org.springframework.security.oauth2.client.registration.ClientRegistrationRepository;
import org.springframework.stereotype.Service;
import org.springframework.util.LinkedMultiValueMap;
import org.springframework.util.MultiValueMap;
import org.springframework.web.client.RestTemplate;

import java.io.IOException;
import java.net.URI;
import java.net.URISyntaxException;
import java.time.Instant;

@Service
@Slf4j
public class TokenService {

    @Value("${spring.security.oauth2.client.provider.walmart.token-uri}")
    private String tokenUri;

    @Value("${spring.security.oauth2.client.registration.walmart-sso.client-id}")
    private String clientId;

    @Value("${spring.security.oauth2.client.registration.walmart-sso.client-secret}")
    private String clientSecret;

    @Value("${oauth2.revoke-token-uri}")
    private String revokeTokenUri;

    private final RestTemplate restTemplate;
    private final OAuth2AuthorizedClientService authorizedClientService;

    public TokenService(RestTemplate restTemplate, OAuth2AuthorizedClientService authorizedClientService) {
        this.restTemplate = restTemplate;
        this.authorizedClientService = authorizedClientService;
    }

    public RefreshTokenDTO refreshAccessToken(String refreshTokenValue) throws URISyntaxException, ParseException, java.text.ParseException, IOException {
        RefreshToken refreshToken = new RefreshToken(refreshTokenValue);

        URI tokenEndpoint = new URI(tokenUri);

        ClientAuthentication clientAuth = new ClientSecretBasic(new ClientID(clientId),
                new Secret(clientSecret));

        AuthorizationGrant refreshTokenGrant = new RefreshTokenGrant(refreshToken);
        TokenRequest request = new TokenRequest(tokenEndpoint, clientAuth, refreshTokenGrant);
        HTTPRequest httpRequest = request.toHTTPRequest();
        HTTPResponse httpResponse = httpRequest.send();

        if (httpResponse.getStatusCode() != HTTPResponse.SC_OK) {
            throw new RuntimeException("Failed to refresh access token");
        }
        JSONObject jsonResponse = httpResponse.getContentAsJSONObject();
        RefreshTokenDTO refreshTokenDTO= new RefreshTokenDTO();
        refreshTokenDTO.setAccessToken(jsonResponse.getAsString("access_token"));
        refreshTokenDTO.setRefreshToken(jsonResponse.getAsString("refresh_token"));
        refreshTokenDTO.setExpiresAt(Instant.now().getEpochSecond()+jsonResponse.getAsNumber("expires_in").longValue()-1);

        return refreshTokenDTO;
    }

    public OAuth2AuthorizedClient getInfoResponse() {
        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
        OAuth2AuthenticationToken oauthToken = (OAuth2AuthenticationToken) authentication;
        OAuth2AuthorizedClient authorizedClient = authorizedClientService.loadAuthorizedClient(
                oauthToken.getAuthorizedClientRegistrationId(),
                oauthToken.getName()
        );
        return  authorizedClient;

    }

    public void revokeToken() {
        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
        OAuth2AuthenticationToken oauthToken = (OAuth2AuthenticationToken) authentication;

        authorizedClientService.removeAuthorizedClient(
                oauthToken.getAuthorizedClientRegistrationId(),
                oauthToken.getName()
        );

//        HttpHeaders headers = new HttpHeaders();
//        headers.setContentType(MediaType.APPLICATION_FORM_URLENCODED);
//        headers.setBasicAuth(clientId, clientSecret);
//
//        MultiValueMap<String, String> map= new LinkedMultiValueMap<>();
//        map.add("token",refreshToken);
//
//        HttpEntity<MultiValueMap<String, String>> request = new HttpEntity<>(map, headers);
//        ResponseEntity<String> response = restTemplate.exchange(
//                revokeTokenUri, HttpMethod.POST, request, String.class);
//        log.info("response:{}",response);
//
//        if (response.getStatusCode().is2xxSuccessful()) {
//            System.out.println("Token revoked successfully.");
//        } else {
//            System.err.println("Failed to revoke token: " + response.getStatusCode());
//        }

    }

}