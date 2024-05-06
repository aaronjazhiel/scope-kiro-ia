package com.walmart.mx.isd.scope.core.config;

import java.text.ParseException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Date;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.http.converter.json.MappingJackson2HttpMessageConverter;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.config.annotation.web.configuration.WebSecurityConfigurerAdapter;
import org.springframework.security.config.annotation.web.configuration.WebSecurityCustomizer;
import org.springframework.security.oauth2.client.endpoint.NimbusAuthorizationCodeTokenResponseClient;
import org.springframework.security.oauth2.client.endpoint.OAuth2AccessTokenResponseClient;
import org.springframework.security.oauth2.client.endpoint.OAuth2AuthorizationCodeGrantRequest;
import org.springframework.security.oauth2.client.registration.ClientRegistration;
import org.springframework.security.oauth2.jwt.Jwt;
import org.springframework.security.oauth2.jwt.JwtDecoder;
import org.springframework.security.oauth2.jwt.JwtDecoderFactory;
import org.springframework.security.oauth2.jwt.JwtException;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.web.header.writers.StaticHeadersWriter;
import org.springframework.security.web.util.matcher.AntPathRequestMatcher;
import org.springframework.web.cors.CorsConfiguration;
import org.springframework.web.cors.CorsConfigurationSource;
import org.springframework.web.cors.UrlBasedCorsConfigurationSource;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.databind.SerializationFeature;
import com.nimbusds.jwt.JWT;
import com.nimbusds.jwt.JWTParser;

import lombok.extern.slf4j.Slf4j;
//securityconfig que esa clse se encargad erealizar el login del sso y decodificar el token
@Configuration
@Slf4j
public class SecurityConfig {
	
	 @Value("${cross.origin.portal}")
	  private String allowedOriginPortal;

	  @Value("${cross.origin.localhost}")
	  private String allowedOriginLocalhost;


	  @Bean
	  public SecurityFilterChain filterChain(HttpSecurity http) throws Exception {


//			http.authorizeRequests().antMatchers("/", "/oauth2/code/**", "/login", "/health", "/error").permitAll()
//					.anyRequest().authenticated().and().csrf().disable().oauth2Login().tokenEndpoint()
//					.accessTokenResponseClient(accessTokenResponseClient());
//			;
	//
//			return http.build();
			
			 http
			 	.cors()
		        .configurationSource(corsFilter())
		        .and()
		        .authorizeRequests()
		        .antMatchers("/", "/login", "/health/**", "/api/**")
		        .permitAll()
		        .anyRequest()
		        .authenticated()
		        .and()
		        .csrf()
		        .disable()
		        .oauth2Login()
		        .tokenEndpoint()
				.accessTokenResponseClient(accessTokenResponseClient())
				.and()
				.defaultSuccessUrl("/oauth-login", true)
				.and()
				.logout().logoutRequestMatcher(new AntPathRequestMatcher("/salir"))
				.deleteCookies("JSESSIONID")
				.clearAuthentication(true)
				.invalidateHttpSession(true)
				.logoutSuccessUrl("/login")
				.and()
				.sessionManagement()
				.invalidSessionUrl("/login");;

		    return http.build();
	  }

	  @Bean
		public OAuth2AccessTokenResponseClient<OAuth2AuthorizationCodeGrantRequest> 
		  accessTokenResponseClient() {
		 
		    return new NimbusAuthorizationCodeTokenResponseClient();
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

	  @Bean
	  public JwtDecoderFactory<ClientRegistration> jwtDecoderFactory() {
	    final JwtDecoder decorder =
	        new JwtDecoder() {

	          @Override
	          public Jwt decode(final String token) throws JwtException {
	            try {
	              return createJwt(token, JWTParser.parse(token));
	            } catch (ParseException e) {
	              e.printStackTrace();
	            }
	            return null;
	          }

	          private Jwt createJwt(final String token, final JWT parsedJwt) {
	            try {
	              final Map<String, Object> headers =
	                  new LinkedHashMap<>(parsedJwt.getHeader().toJSONObject());
	              final Map<String, Object> claims = parsedJwt.getJWTClaimsSet().getClaims();
	              final Map<String, Object> claimsHMap = new HashMap<>();

	              for (final String key : parsedJwt.getJWTClaimsSet().getClaims().keySet()) {
	                Object value = parsedJwt.getJWTClaimsSet().getClaims().get(key);
	                if (key.equals("exp") || key.equals("iat")) {
	                  value = ((Date) value).toInstant();
	                }
	                claimsHMap.put(key, value);
	              }
	              claims.forEach((k, v) -> log.info(k + " " + v));

	              return Jwt.withTokenValue(token)
	                  .headers(h -> h.putAll(headers))
	                  .claims(c -> c.putAll(claimsHMap))
	                  .build();
	            } catch (final Exception e) {
	              e.printStackTrace();
	              throw new JwtException(String.format("Error:%s", e));
	            }
	          }
	        };
	    return context -> decorder;
	  }
	
}
