package com.walmart.mx.isd.scope.core.utils;

import com.walmart.mx.isd.scope.core.dto.UserInfoRequest;
import com.walmart.mx.isd.scope.core.exception.BusinessException;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.HttpEntity;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpMethod;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.oauth2.client.OAuth2AuthorizedClientService;
import org.springframework.security.oauth2.server.resource.authentication.BearerTokenAuthentication;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

import java.util.Collections;
import java.util.Map;

@Service
@Slf4j
public class ExternalService {

    private final RestTemplate restTemplate;
    private final Utileria utileria;

    @Value("${spring.security.oauth2.client.provider.walmart.user-info-uri}")
    String userInfoUri;

    public ExternalService(RestTemplate restTemplate, OAuth2AuthorizedClientService authorizedClientService, Utileria utileria) {
        this.restTemplate = restTemplate;
        this.utileria = utileria;
    }

    public UserInfoRequest getUserInfo() {
        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
        BearerTokenAuthentication oauthToken = (BearerTokenAuthentication) authentication;
        String  accessToken = oauthToken.getToken().getTokenValue();
        UserInfoRequest userInfoResponse = new UserInfoRequest();
        HttpHeaders headers = new HttpHeaders();
        headers.setBearerAuth(accessToken);
        HttpEntity<String> entity = new HttpEntity<>(headers);

        ResponseEntity<Map> response = restTemplate.exchange(userInfoUri, HttpMethod.GET, entity, Map.class);
        log.info("ResponseServiceOpenInfo:{}",response.getStatusCode());

        userInfoResponse.setCuenta(response.getBody().get("name").toString());
        userInfoResponse.setNombreUsuario(response.getBody().get("displayName").toString());
        userInfoResponse.setCorreo(response.getBody().get("mail").toString());
        userInfoResponse.setGrupos(Collections.singletonList(response.getBody().get("memberOf").toString()));

        return userInfoResponse;
    }
}

