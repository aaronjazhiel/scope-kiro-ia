package com.walmart.mx.isd.scope.core;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.PropertySource;
//import org.springframework.session.jdbc.config.annotation.web.http.EnableJdbcHttpSession;

@SpringBootApplication
@PropertySource(value = "file:/etc/secrets/walmoov_db.properties", ignoreResourceNotFound = false) 
public class ScopecoreApplication {

	public static void main(String[] args) {
		SpringApplication.run(ScopecoreApplication.class, args);
	}

}
