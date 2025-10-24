package com.edunath.edunova.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.config.annotation.web.configurers.AbstractHttpConfigurer;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.web.util.matcher.AntPathRequestMatcher;

@Configuration
@EnableWebSecurity
public class WebSecurityConfig {

    /**
     * Configures the security filter chain.
     * Permits access to static files, registration, and public notifications.
     * Secures all other API endpoints.
     */
    @Bean
    public SecurityFilterChain filterChain(HttpSecurity http) throws Exception {
        http
            // Disable CSRF (due to configuration in application.properties)
            .csrf(AbstractHttpConfigurer::disable)
            // Configure authorization rules
            .authorizeHttpRequests(authz -> authz
                // Allow unauthenticated access to public resources and endpoints
                .requestMatchers(
                    "/",
                    "/index.html",
                    "/css/**",
                    "/js/**",
                    "/notifications/**", // Public notifications API
                    "/api/students/register" // Public registration API
                ).permitAll()
                // Require authentication for all /api/students endpoints (except register)
                .requestMatchers("/api/students/**").authenticated()
                // Require authentication for the student dashboard
                .requestMatchers("/student_dashboard.html").authenticated()
                // Require authentication for all other requests
                .anyRequest().authenticated()
            )
            // Configure form login (uses Spring's default /login action)
            .formLogin(form -> form
                .loginPage("/index.html") // Redirect unauthenticated users to the index page
                .defaultSuccessUrl("/student_dashboard.html", true) // Redirect after successful login
                .permitAll()
            )
            // Configure logout
            .logout(logout -> logout
                .logoutRequestMatcher(new AntPathRequestMatcher("/logout"))
                .logoutSuccessUrl("/index.html")
                .permitAll()
            );

        return http.build();
    }

    /**
     * Defines the password encoder for securely hashing passwords.
     */
    @Bean
    public PasswordEncoder passwordEncoder() {
        return new BCryptPasswordEncoder();
    }
}