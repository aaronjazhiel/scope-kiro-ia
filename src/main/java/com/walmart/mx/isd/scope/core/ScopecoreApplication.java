package com.walmart.mx.isd.scope.core;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.autoconfigure.domain.EntityScan;
import org.springframework.context.annotation.PropertySource;
import org.springframework.data.jpa.repository.config.EnableJpaRepositories;

@SpringBootApplication
@PropertySource(value = "file:C:\\Users\\vn577nh\\etc\\secrets\\scope_db.properties", ignoreResourceNotFound = false)
public class ScopecoreApplication {

	public static void main(String[] args) {
		SpringApplication.run(ScopecoreApplication.class, args);
	}
	
}
