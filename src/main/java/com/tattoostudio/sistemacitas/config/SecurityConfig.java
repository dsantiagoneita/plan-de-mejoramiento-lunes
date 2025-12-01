package com.tattoostudio.sistemacitas.config;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.config.annotation.authentication.configuration.AuthenticationConfiguration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;

@Configuration
@EnableWebSecurity
public class SecurityConfig {

        @Autowired
        private com.tattoostudio.sistemacitas.service.CustomUserDetailsService userDetailsService;

        @Autowired
        private CustomAuthenticationSuccessHandler successHandler;

        @Bean
        public SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception {
                http
                                .csrf(csrf -> csrf
                                                .ignoringRequestMatchers("/api/**")) // Disable CSRF for REST APIs
                                .authorizeHttpRequests((requests) -> requests
                                                // APIs públicas PRIMERO (solo para desarrollo/pruebas)
                                                .requestMatchers("/api/**").permitAll()
                                                .requestMatchers(
                                                                org.springframework.boot.autoconfigure.security.servlet.PathRequest
                                                                                .toStaticResources()
                                                                                .atCommonLocations())
                                                .permitAll()
                                                .requestMatchers("/", "/login", "/register", "/assets/**", "/images/**")
                                                .permitAll()
                                                // All authenticated users have access to all CRUDs
                                                .requestMatchers("/usuarios/**", "/profesionales/**", "/servicios/**",
                                                                "/citas/**", "/perfil/**")
                                                .authenticated()
                                                .anyRequest().authenticated())
                                .formLogin((form) -> form
                                                .loginPage("/login")
                                                .usernameParameter("email") // Use email as username
                                                .successHandler(successHandler)
                                                .permitAll())
                                .logout((logout) -> logout
                                                .logoutSuccessUrl("/login?logout")
                                                .permitAll());

                return http.build();
        }

        @Bean
        public PasswordEncoder passwordEncoder() {
                return new BCryptPasswordEncoder();
        }

        @Bean
        public AuthenticationManager authenticationManager(AuthenticationConfiguration authenticationConfiguration)
                        throws Exception {
                return authenticationConfiguration.getAuthenticationManager();
        }
}
