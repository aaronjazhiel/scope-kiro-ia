package com.walmart.mx.isd.scope.core.controller;

import java.text.ParseException;
import java.util.Base64;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.oauth2.client.authentication.OAuth2AuthenticationToken;
import org.springframework.security.oauth2.core.oidc.user.DefaultOidcUser;
import org.springframework.security.oauth2.core.user.OAuth2User;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestHeader;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.nimbusds.jose.util.StandardCharset;
import com.walmart.mx.isd.scope.core.model.PrototipoModelo;


import com.walmart.mx.isd.scope.core.services.PrototipoService;
import com.walmart.mx.isd.scope.core.utils.JwtUtil;

import lombok.extern.slf4j.Slf4j;
//Controlador de las peticiones http a la tabla catalogos
@RestController
@RequestMapping("/api")
@Slf4j
public class PrototipoController {
// Autowired que inyecta las dependecias de la clase prototipoService
	@Autowired
	PrototipoService prototipoService;
	
	
	@Autowired
	private JwtUtil jwtUtil;
	
// Peticion que Busca los protitipos con base en su id de formato
	@GetMapping(path = "/obtener/prototipos/{idFormato}", produces = MediaType.APPLICATION_JSON_VALUE)
	public  ResponseEntity<List<PrototipoModelo>> prototipos(@RequestHeader (name = "token", required = true) String token,
			@RequestHeader (name = "user", required = true) String user,
			@RequestHeader (name = "expire", required = true) String expire,
			@PathVariable("idFormato") long idFormato){
		log.info("MS para buscar prototipos correspondientes al id de formato: "+idFormato);
		try {
			byte [] expireBytes = Base64.getDecoder().decode(expire);
			String expireAt = new String (expireBytes, StandardCharset.UTF_8);
			if (!jwtUtil.validateToken(token, expireAt, user)) {
				return ResponseEntity.status(HttpStatus.UNAUTHORIZED).body(null);
			}
		} catch (Exception e) {
			e.printStackTrace();
			log.error("Error en validacion de token");
			return ResponseEntity.status(HttpStatus.UNAUTHORIZED).body(null);
		}
		return ResponseEntity.ok().body(prototipoService.getPrototipos(idFormato));
	}


}
