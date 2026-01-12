package com.example.demo.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.Customizer;
import org.springframework.security.config.annotation.method.configuration.EnableMethodSecurity;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.provisioning.InMemoryUserDetailsManager;
import org.springframework.security.web.SecurityFilterChain;
@Configuration 
@EnableMethodSecurity
public class SecurityConfig {
       


    @Bean 
     public SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception {
            http
            // For Postman/API testing (otherwise POST may 403 due to CSRF)
            .csrf(csrf -> csrf.disable())

            .authorizeHttpRequests(auth -> auth
                // POST /books => only LIBRARIAN
                
                // anything else must be authenticated (or you can permitAll)
                .anyRequest().authenticated()
            )
            // Basic Auth is easiest in Postman
            .httpBasic(Customizer.withDefaults());

        return http.build();
     }   
    @Bean
    public UserDetailsService userDetailsService(PasswordEncoder encoder) {
        UserDetails librarian = User.withUsername("librarian")
                .password(encoder.encode("lib123"))
                .roles("LIBRARIAN")
                .build();

        UserDetails member = User.withUsername("member")
                .password(encoder.encode("mem123"))
                .roles("MEMBER")
                .build();

        return new InMemoryUserDetailsManager(librarian, member);
    }

    @Bean
    public PasswordEncoder passwordEncoder() {
        return new BCryptPasswordEncoder();
    }


}
