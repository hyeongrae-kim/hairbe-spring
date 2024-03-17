package com.example.hairbackend;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cache.annotation.EnableCaching;
import org.springframework.context.annotation.EnableAspectJAutoProxy;
import org.springframework.security.config.annotation.method.configuration.EnableGlobalMethodSecurity;

@SpringBootApplication
//@EnableGlobalMethodSecurity(prePostEnabled = true)
@EnableAspectJAutoProxy
@EnableCaching
public class HairBackendApplication {
	public static void main(String[] args) {
		SpringApplication.run(HairBackendApplication.class, args);
	}
}
