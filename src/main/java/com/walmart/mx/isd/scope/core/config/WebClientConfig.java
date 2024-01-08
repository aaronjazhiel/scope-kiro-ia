package com.walmart.mx.isd.scope.core.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.reactive.function.client.WebClient;
// webclient es un bean configurado para consumir apis externas
/**
 * Configuration WebClient
 *
 * @author Jorge Heras
 * @since Mar 09 2023
 */
@Configuration
public class WebClientConfig {
  @Bean
  public WebClient getWebClientBuilder(WebClient.Builder webClientBuilder) {
    return webClientBuilder.build();
  }
}
