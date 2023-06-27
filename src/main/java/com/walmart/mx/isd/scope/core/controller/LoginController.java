package com.walmart.mx.isd.scope.core.controller;

import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.List;
import java.util.Map;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;


import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.oauth2.core.oidc.user.DefaultOidcUser;
import org.springframework.security.web.DefaultRedirectStrategy;
import org.springframework.security.web.RedirectStrategy;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.bind.support.SessionStatus;
import org.springframework.web.servlet.ModelAndView;



import lombok.extern.slf4j.Slf4j;

@Slf4j
@RestController
public class LoginController {

	private RedirectStrategy redirectStrategy = new DefaultRedirectStrategy();

	@CrossOrigin
    @GetMapping(path = {"/api/status"}, produces = MediaType.APPLICATION_JSON_VALUE)
    public ResponseEntity<?> status() {
        return ResponseEntity.status(HttpStatus.OK)
                .body("status: UP");
    }
	
	@RequestMapping(value = "/salir")
	public void invalidateSession(HttpServletRequest request, HttpServletResponse response,
			SessionStatus status, HttpSession session) throws IOException {

		HttpServletRequest httpReq = (HttpServletRequest) request;
        HttpServletResponse httpResp = (HttpServletResponse) response;
		status.setComplete();
		session.invalidate();
		request.getSession().invalidate();
		
        StringBuffer requestURL = httpReq.getRequestURL();
        log.info("Valor header: "+httpReq.getHeader("x-forwarded-proto"));
        if ("http".equalsIgnoreCase(httpReq.getHeader("x-forwarded-proto"))) {
           
            httpResp.sendRedirect("https" + requestURL.substring(requestURL.indexOf(":")));
        } else {
           redirectStrategy.sendRedirect(request, response, "/");
        }
	}
	
	
	

}
