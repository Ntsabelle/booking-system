package com.example.bookingsystem.config;

import org.springframework.boot.autoconfigure.security.servlet.PathRequest;
import org.springframework.boot.web.servlet.FilterRegistrationBean;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.http.HttpMethod;
import org.springframework.security.web.util.matcher.AntPathRequestMatcher;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.web.SecurityFilterChain;

/**
 * Configures Spring Security for the application.
 * Sets up endpoint permissions and registers the JWT filter.
 */
@Configuration
public class SecurityConfig {
    /**
     * Configures HTTP security, endpoint permissions, and disables CSRF for APIs.
     * Allows public access to booking and admin login endpoints.
     * Disables frame options for H2 console access.
     */
    @Bean
    public SecurityFilterChain filterChain(HttpSecurity http) throws Exception {
        http
                .csrf(csrf -> csrf.disable())
                .authorizeHttpRequests(auth -> auth
                        // Allow booking appointments (POST)
                        .requestMatchers(new AntPathRequestMatcher("/api/appointments", "POST")).permitAll()

                        // Allow admin login (POST)
                        .requestMatchers(new AntPathRequestMatcher("/api/admin/login", "POST")).permitAll()

                        // Allow all other appointment endpoints
                        .requestMatchers(new AntPathRequestMatcher("/api/appointments/**")).permitAll()

                        // Allow branches and H2 console
                        .requestMatchers(new AntPathRequestMatcher("/api/branches")).permitAll()
                        .requestMatchers(PathRequest.toH2Console()).permitAll()

                        // Everything else
                        .anyRequest().permitAll()
                )
                .headers(headers -> headers.frameOptions().disable()); // Needed for H2 console

        return http.build();
    }
    /**
     * Registers the JwtFilter to protect appointment endpoints.
     * Only requests to /api/appointments/* will be filtered for JWT authentication.
     */
    @Bean
    public FilterRegistrationBean<JwtFilter> jwtFilter() {
        FilterRegistrationBean<JwtFilter> registrationBean = new FilterRegistrationBean<>();
        registrationBean.setFilter(new JwtFilter());
        registrationBean.addUrlPatterns("/api/appointments/*"); // protect endpoints
        return registrationBean;
    }
}


