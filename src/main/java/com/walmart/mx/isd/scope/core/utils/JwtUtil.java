package com.walmart.mx.isd.scope.core.utils;

import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.function.Function;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.stereotype.Component;

import com.walmart.mx.isd.scope.core.services.UsuariosService;

import io.jsonwebtoken.Claims;
import io.jsonwebtoken.Jwts;

@Component
public class JwtUtil {

	@Value("${client_secret}")
	private String clientSecret;
	
	@Autowired
	UsuariosService usuariosService;
	
	SimpleDateFormat formatter = new SimpleDateFormat("yyyy-MM-dd hh:mm:ss");

	public String extractUsername(String token) {
		return extractClaim(token, Claims::getSubject);
	}

	public Date extractExpiration(String token) {
		return extractClaim(token, Claims::getExpiration);
	}

	public <T> T extractClaim(String token, Function<Claims, T> claimsResolver) {
		final Claims claims = extractAllClaims(token);
		return claimsResolver.apply(claims);
	}

	private Claims extractAllClaims(String token) {
		return Jwts.parser().setSigningKey(clientSecret).parseClaimsJws(token).getBody();
	}

	public boolean isTokenExpired(String token, String expireAt) throws ParseException {
		Date date = formatter.parse(expireAt);
		Date tiempoReal = formatter.parse(formatter.format(new Date()));
		Boolean invalid = date.before(tiempoReal);
		return invalid;
	}

	public boolean validateToken(String token, String expireAt, String user) throws ParseException {
		Boolean notExpired = isTokenExpired(token, expireAt);
		Boolean tokenEqual = usuariosService.loadByUsuario(user) == null ? true : usuariosService.loadByUsuario(user).getToken().equals(token.trim());
		if (!notExpired && tokenEqual) {
			return true;
		}
		return  false;
	}

}
