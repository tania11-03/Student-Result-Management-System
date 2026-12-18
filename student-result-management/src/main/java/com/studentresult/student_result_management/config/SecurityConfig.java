package com.studentresult.student_result_management.config;

import com.studentresult.student_result_management.service.JWTService;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.http.HttpMethod;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.dao.DaoAuthenticationProvider;
import org.springframework.security.config.annotation.authentication.configuration.AuthenticationConfiguration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.http.SessionCreationPolicy;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.web.authentication.UsernamePasswordAuthenticationFilter;

@Configuration
public class SecurityConfig {
    @Bean
    public PasswordEncoder passwordEncoder(){
        return new BCryptPasswordEncoder();
    }


    @Bean
    public SecurityFilterChain securityFilterChain(HttpSecurity http,
                                                   JWTService jwtService,
                                                   UserDetailsService userDetailsService)
            throws Exception {


        JwtAuthenticationFilter jwtFilter=new JwtAuthenticationFilter(jwtService,userDetailsService);

        http
                .csrf(csrf -> csrf.disable())
                .sessionManagement(session->session.sessionCreationPolicy(SessionCreationPolicy.STATELESS))
                .authorizeHttpRequests(auth->auth.requestMatchers("/api/auth/register","/api/auth/login").permitAll()
                        .requestMatchers("/api/auth/register-teacher")
                        .hasRole("ADMIN")
                        // Admin permissions
                        .requestMatchers("/api/users/**").hasRole("ADMIN")


                        .requestMatchers(
                                HttpMethod.POST, "/api/students/**"
                        ).hasRole("ADMIN")

                        .requestMatchers(
                                HttpMethod.PUT, "/api/students/**"
                        ).hasRole("ADMIN")

                        .requestMatchers(
                                HttpMethod.DELETE, "/api/students/**"
                        ).hasRole("ADMIN")

                        // Subject management
                        .requestMatchers("/api/subjects/**").hasAnyRole("ADMIN", "TEACHER")

                        .requestMatchers(HttpMethod.GET, "/api/results/my-results").hasRole("STUDENT")
                        // Result management
                        .requestMatchers(
                                HttpMethod.POST, "/api/results/**"
                        ).hasAnyRole("ADMIN", "TEACHER")

                        .requestMatchers(HttpMethod.PUT, "/api/results/*/publish").hasRole("ADMIN")

                        .requestMatchers(
                                HttpMethod.PUT, "/api/results/**"
                        ).hasAnyRole("ADMIN", "TEACHER")

                        .requestMatchers(
                                HttpMethod.DELETE, "/api/results/**"
                        ).hasRole("ADMIN")

                        .requestMatchers(
                                HttpMethod.GET, "/api/results/**"
                        ).authenticated().
                        anyRequest().authenticated()).addFilterBefore(jwtFilter, UsernamePasswordAuthenticationFilter.class);


        return http.build();
    }

    @Bean
    public AuthenticationManager authenticationManager(
            AuthenticationConfiguration config) throws Exception {
        return config.getAuthenticationManager();
    }

    @Bean
    public DaoAuthenticationProvider authenticationProvider(
            UserDetailsService userDetailsService,
            PasswordEncoder passwordEncoder) {

        DaoAuthenticationProvider provider =
                new DaoAuthenticationProvider(userDetailsService);

        provider.setPasswordEncoder(passwordEncoder);

        return provider;
    }
}
