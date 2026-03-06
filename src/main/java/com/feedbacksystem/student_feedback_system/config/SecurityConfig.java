package com.feedbacksystem.student_feedback_system.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.dao.DaoAuthenticationProvider;
import org.springframework.security.config.annotation.authentication.configuration.AuthenticationConfiguration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.config.http.SessionCreationPolicy;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;

import com.feedbacksystem.student_feedback_system.security.CustomUserDetailsService;

@Configuration
@EnableWebSecurity
public class SecurityConfig {
    
    
    private final CustomUserDetailsService customUserDetailsService;

    public SecurityConfig(CustomUserDetailsService customUserDetailsService) {
        this.customUserDetailsService = customUserDetailsService;
    }

    @Bean
     SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception {
        http
                .csrf(csrf -> csrf.disable())  
                .authorizeHttpRequests(auth -> auth
                 
                //Public endpoints

                .requestMatchers("/api/auth/register-student").permitAll()
                .requestMatchers("/api/auth/login").permitAll()
                .requestMatchers("/api/users/faculties/by-course/**").permitAll()


                .requestMatchers("/api/courses/create").hasRole("ADMIN")
                .requestMatchers("/api/courses", "/api/courses/**").permitAll()


                 //Admin end points
                .requestMatchers("/api/auth/register-faculty").hasRole("ADMIN")
                .requestMatchers("/api/feedback/export/**").hasRole("ADMIN")
                //.requestMatchers("/api/courses/create").hasRole("ADMIN")

                 
                //Students only endpoints
                .requestMatchers("/api/feedback/submit").hasRole("STUDENT")

                //Faculty only endpoints
                .requestMatchers("/api/feedback/faculty/**").hasRole("FACULTY")
                
                .anyRequest().authenticated()
                )

                .formLogin(login -> login.disable()) 
                .httpBasic(basic -> basic.disable())
                .sessionManagement(management -> management.sessionCreationPolicy(SessionCreationPolicy.IF_REQUIRED))
                .authenticationProvider(authenticationProvider());

        return http.build();
    }

 
    

     @Bean
        AuthenticationManager authenticationManager(
        AuthenticationConfiguration config) throws Exception {
        return config.getAuthenticationManager();
    }

    @Bean
     DaoAuthenticationProvider authenticationProvider() {
        DaoAuthenticationProvider provider = new DaoAuthenticationProvider();
        provider.setUserDetailsService(customUserDetailsService);
        provider.setPasswordEncoder(passwordEncoder());
        return provider;
    }

    @Bean
     BCryptPasswordEncoder passwordEncoder() {
        return new BCryptPasswordEncoder();
    }
}