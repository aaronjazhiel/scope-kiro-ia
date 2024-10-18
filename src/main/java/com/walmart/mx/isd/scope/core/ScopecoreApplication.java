package com.walmart.mx.isd.scope.core;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.PropertySource;

@SpringBootApplication
@PropertySource(value = "file:/etc/secrets/scope_db.properties", ignoreResourceNotFound = false)
public class ScopecoreApplication {

	public static void main(String[] args) {
		SpringApplication.run(ScopecoreApplication.class, args);
	}
	
}
