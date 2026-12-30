package com.cvr.studentmgmtapp.configuration;



import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.crypto.factory.PasswordEncoderFactories;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.provisioning.InMemoryUserDetailsManager;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.http.SessionCreationPolicy;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.http.HttpMethod;

@Configuration
@EnableWebSecurity
public class SecurityConfig {

    @Bean
    public PasswordEncoder passwordEncoder() {
        return PasswordEncoderFactories.createDelegatingPasswordEncoder();
    }

    @Bean
    public UserDetailsService userDetailsService(PasswordEncoder passwordEncoder) {
        return new InMemoryUserDetailsManager(
                User.withUsername("hod")
                        .password(passwordEncoder.encode("hod123"))
                        .roles("HOD")
                        .build(),
                User.withUsername("faculty")
                        .password(passwordEncoder.encode("faculty123"))
                        .roles("FACULTY")
                        .build(),

                User.withUsername("student")
                        .password(passwordEncoder.encode("student123"))
                        .roles("STUDENT")
                        .build()
        );
    }

    
@Bean
public SecurityFilterChain filterChain(HttpSecurity http) throws Exception {

    http
        .csrf(csrf -> csrf.disable())

        .sessionManagement(session -> session
            .sessionCreationPolicy(SessionCreationPolicy.STATELESS)
        )
        .authorizeHttpRequests(authorize -> authorize
            .requestMatchers(
                "/error",
                "/swagger-ui.html",
                "/swagger-ui/**",
                "/v3/api-docs/**"
            ).permitAll()
            .requestMatchers(HttpMethod.GET, "/students/**", "/courses/**")
                .hasAnyRole("HOD", "FACULTY", "STUDENT")
            .requestMatchers(HttpMethod.POST, "/students/**")
                .hasRole("HOD")
            .requestMatchers(HttpMethod.POST, "/courses/**")
                .hasAnyRole("HOD", "FACULTY")
            .requestMatchers(HttpMethod.PUT, "/students/**", "/courses/**")
                .hasAnyRole("HOD", "FACULTY")

            .anyRequest().authenticated()
        )

        .httpBasic(basic -> {});

    return http.build();
}

}