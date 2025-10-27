
package com.example.demo.config;

import com.example.demo.service.EmployeeUserDetailsService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.config.Customizer;
import org.springframework.security.config.annotation.authentication.configuration.AuthenticationConfiguration;
import org.springframework.security.config.annotation.method.configuration.EnableMethodSecurity;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;

@Configuration
@EnableWebSecurity
@EnableMethodSecurity(prePostEnabled = true)
public class SecurityConfig {

    @Autowired
    private EmployeeUserDetailsService employeeUserDetailsService;

    @Bean
    public PasswordEncoder passwordEncoder() {
        return new BCryptPasswordEncoder();
    }
//
//    @Autowired
//    private AuthenticationManager authenticationManager;

    // ✅ Modern way to expose AuthenticationManager in Spring Security 6+
    @Bean
    public AuthenticationManager authenticationManager(AuthenticationConfiguration authenticationConfiguration)
            throws Exception {
        return authenticationConfiguration.getAuthenticationManager();
    }

    @Bean
    public SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception {
        System.out.println("securityFilterChain");

        http
                .csrf(csrf -> csrf.disable()) // disable CSRF for APIs / Postman testing
                .authorizeHttpRequests(auth -> auth
                        .requestMatchers("/public/**", "/welcome", "/h2-console/**", "/create", "/authenticate").permitAll()
                        .requestMatchers("/user/**", "/hello", "/all").hasAnyRole("MANAGER", "HR")
                        .requestMatchers("/{id}").hasAnyRole("EMPLOYEE")
                        .anyRequest().authenticated()
                )
                .headers(headers -> headers.frameOptions(frame -> frame.sameOrigin())) // enable H2 console
                .httpBasic(Customizer.withDefaults()); // enable Basic Auth

        return http.build();
    }
//    public AuthenticationManager authenticationConfiguration(AuthenticationConfiguration authenticationConfiguration) throws Exception {
//        return authenticationConfiguration.getAuthenticationManager();
//    }
}
