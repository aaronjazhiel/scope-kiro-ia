package com.walmart.mx.isd.scope.core.controller;
import com.walmart.mx.isd.scope.core.dto.CommonHttpHeaders;
import org.springframework.http.HttpHeaders;

public class BaseController {
    protected String getRemoteIPAddress(HttpHeaders headers){
        return headers.containsKey(CommonHttpHeaders.REMOTE_IP_HEADER) && !headers.get(CommonHttpHeaders.REMOTE_IP_HEADER).isEmpty() ? headers.get(CommonHttpHeaders.REMOTE_IP_HEADER).get(0) : "0.0.0.0";
    }

    protected String getBearerToken(HttpHeaders headers){
        return headers.containsKey(CommonHttpHeaders.AUTHORIZATION_HEADER) && !headers.get(CommonHttpHeaders.AUTHORIZATION_HEADER).isEmpty() ? headers.get(CommonHttpHeaders.AUTHORIZATION_HEADER).get(0) : null;
    }

}
