package com.example.Redbus.Config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.http.HttpMethod;
import org.springframework.security.config.Customizer;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.crypto.password.NoOpPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;

import com.example.Redbus.entity.User;
import com.example.Redbus.repository.UserRepository;

@Configuration
@EnableWebSecurity
public class SecurityConfig {

    @Bean
    SecurityFilterChain filterChain(HttpSecurity http) throws Exception {
        http
            .csrf(csrf -> csrf.disable())
            .authorizeHttpRequests(auth -> auth
                .requestMatchers("/user/**").permitAll()
                
                .requestMatchers(HttpMethod.GET, "/bus/**").permitAll()
                .requestMatchers(HttpMethod.POST, "/bus/**").hasRole("ADMIN")
                
                .requestMatchers(HttpMethod.GET, "/booking/**").permitAll()
                .requestMatchers(HttpMethod.POST, "/booking/**").hasAnyRole("ADMIN","USER")
                .requestMatchers(HttpMethod.DELETE, "/booking/**")
                .hasAnyRole("ADMIN", "USER")
                .anyRequest().authenticated()
            )
            .httpBasic(Customizer.withDefaults());

        return http.build();
    }

    @Bean
    UserDetailsService userDetailsService(UserRepository userRepository) {

        return username -> {

            User user = userRepository.findByEmail(username).orElseThrow(() ->
                new RuntimeException("User not found with email: " + username)
            );

            return org.springframework.security.core.userdetails.User
                    .withUsername(user.getEmail())
                    .password(user.getPassword())
                    .roles(user.getRole().toUpperCase())
                    .build();
        };
    }

    @Bean
    PasswordEncoder passwordEncoder() {
        return  NoOpPasswordEncoder.getInstance();
    }
}