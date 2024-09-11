package com.walmart.mx.isd.scope.core.config;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.databind.SerializationFeature;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.http.converter.json.MappingJackson2HttpMessageConverter;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.config.annotation.web.configuration.WebSecurityConfigurerAdapter;
import org.springframework.security.config.annotation.web.configuration.WebSecurityCustomizer;
import org.springframework.security.oauth2.server.resource.introspection.OpaqueTokenIntrospector;
import org.springframework.web.cors.CorsConfiguration;
import org.springframework.web.cors.CorsConfigurationSource;
import org.springframework.web.cors.UrlBasedCorsConfigurationSource;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;


//securityconfig que esa clse se encargad erealizar el login del sso y decodificar el token
@Configuration
@Slf4j
@EnableWebSecurity
public class SecurityConfig  extends  WebSecurityConfigurerAdapter{

	@Value("${cross.origin.portal}")
	private String allowedOriginPortal;

	@Value("${cross.origin.localhost}")
	private String allowedOriginLocalhost;

	@Value("${spring.security.oauth2.resourceserver.opaquetoken.introspection-uri}")
	private String introspectionUri;

	@Value("${spring.security.oauth2.resourceserver.opaquetoken.client-id}")
	private String clientId;

	@Value("${spring.security.oauth2.resourceserver.opaquetoken.client-secret}")
	private String clientSecret;



	@Override
	protected void configure(HttpSecurity http) throws Exception {
		http
				.cors()
				.configurationSource(corsFilter()).and()
				.authorizeHttpRequests(authorizeRequests ->
						authorizeRequests
								.antMatchers("/", "/health/**").permitAll()
								.anyRequest().authenticated()               // Otras rutas requieren autenticación
				)
				.oauth2ResourceServer(oauth2 ->
						oauth2
								.opaqueToken()  // Para tokens opacos
								.introspectionUri(introspectionUri)
								.introspectionClientCredentials(clientId,""));
	}

	@Bean
	public CorsConfigurationSource corsFilter() {
		final List<String> allowedOrigins = new ArrayList<>();
		allowedOrigins.add(allowedOriginPortal);
		allowedOrigins.add(allowedOriginLocalhost);

		final CorsConfiguration config = new CorsConfiguration();
		config.setAllowedOrigins(allowedOrigins);
		config.setAllowedMethods(Collections.singletonList("*"));
		config.setAllowCredentials(true);
		config.setAllowedHeaders(Collections.singletonList("*"));
		config.setMaxAge(3600L);
		UrlBasedCorsConfigurationSource source = new UrlBasedCorsConfigurationSource();
		source.registerCorsConfiguration("/**", config);
		return source;
	}

	@Bean
	public WebSecurityCustomizer webSecurityCustomizer() {
		return web -> web.ignoring().antMatchers("/css/**", "/js/**", "/img/**", "/lib/**");
	}

	@Bean
	public MappingJackson2HttpMessageConverter objectMapper() {
		final ObjectMapper mapper = new ObjectMapper();
		mapper.configure(SerializationFeature.FAIL_ON_EMPTY_BEANS, false);
		return new MappingJackson2HttpMessageConverter(mapper);
	}

}