package com.arif.restapi.socialmedia.security;

import static org.springframework.security.config.Customizer.withDefaults;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.web.SecurityFilterChain;

@Configuration
public class SpringSecurityConfiguration {

	@Bean
	public SecurityFilterChain filterChain(HttpSecurity http) throws Exception {
		
		//1. all request should be authenticated
		http.authorizeHttpRequests( 
				auth -> auth.anyRequest().authenticated());
		
		//2. if any req is not authentiacted a web is shown
		
		http.httpBasic(withDefaults());  //search for Customizer class and look for withDefaults() method and copy qualified name
		
		//3. disable CSRF for post, put actions
		
		http.csrf().disable();
		
		return http.build();
		
		
	}
	
}
