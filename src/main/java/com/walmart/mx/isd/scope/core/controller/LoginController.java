package com.walmart.mx.isd.scope.core.controller;

import java.io.IOException;
import java.util.Base64;

import javax.servlet.ServletException;
import javax.servlet.http.Cookie;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import org.springframework.beans.factory.annotation.Value;

import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.oauth2.core.oidc.user.DefaultOidcUser;
import org.springframework.security.web.DefaultRedirectStrategy;
import org.springframework.security.web.RedirectStrategy;
import org.springframework.security.web.authentication.AuthenticationSuccessHandler;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import lombok.extern.slf4j.Slf4j;

@Slf4j
@RestController
public class LoginController implements AuthenticationSuccessHandler {

	@Value("${success.login}")
	private String successLogin;
	
	@Override
	public void onAuthenticationSuccess(HttpServletRequest request, HttpServletResponse response,
			Authentication authentication) throws IOException, ServletException {
		RedirectStrategy redirectStrategy = new DefaultRedirectStrategy();
		DefaultOidcUser principal = (DefaultOidcUser) SecurityContextHolder.getContext().getAuthentication()
				.getPrincipal();
		if (principal instanceof DefaultOidcUser) {
			log.info("InfoUsuario: "+principal.getUserInfo().toString());
			redirectStrategy.sendRedirect(request, response, successLogin);

		}

	}
	
	@GetMapping ("/api/perfilamiento")
	public void getPerfil (HttpServletRequest request, HttpServletResponse response) {
		log.info("perfilamiento");
	}

}
