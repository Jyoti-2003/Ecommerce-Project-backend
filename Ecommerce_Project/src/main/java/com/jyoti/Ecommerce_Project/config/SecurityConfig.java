package com.jyoti.Ecommerce_Project.config; // package where this config class is stored

import com.jyoti.Ecommerce_Project.Service.UserDetailsServiceImpl; // custom user service
import org.springframework.beans.factory.annotation.Autowired; // used for dependency injection
import org.springframework.context.annotation.Bean; // used to define beans
import org.springframework.context.annotation.Configuration; // marks this class as configuration
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.dao.DaoAuthenticationProvider; // used for DB-based authentication
import org.springframework.security.config.annotation.web.builders.HttpSecurity; // used to configure security
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity; // enable spring security
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder; // password hashing
import org.springframework.security.crypto.password.PasswordEncoder; // interface for password encoding
import org.springframework.security.web.SecurityFilterChain; // security filter chain
import org.springframework.web.cors.CorsConfiguration; // CORS configuration class
import org.springframework.web.cors.CorsConfigurationSource; // source of CORS config
import org.springframework.web.cors.UrlBasedCorsConfigurationSource; // URL-based CORS config

import java.util.List; // for list usage

@Configuration // tells Spring this is a configuration class
@EnableWebSecurity // enables Spring Security
public class SecurityConfig {

    @Autowired
    private UserDetailsServiceImpl userDetailsService;
    // inject custom user details service (used for login/authentication)

    @Bean
    public SecurityFilterChain filterChain(HttpSecurity http) throws Exception {
        http
                .cors(cors -> cors.configurationSource(corsConfigurationSource()))
                // enable CORS using custom configuration

                .csrf(csrf -> csrf.disable())
                // disable CSRF (needed for APIs / frontend apps)

                .httpBasic(basic -> basic.disable())
                // disable default browser popup login

                .authenticationProvider(authenticationProvider())
                // use custom authentication provider

                .authorizeHttpRequests(auth -> auth
                                .anyRequest().permitAll()
                        // allow all requests (no backend restriction)
                )

                .logout(logout -> logout
                                .logoutUrl("/logout")
                                // URL to trigger logout

                                .logoutSuccessUrl("http://127.0.0.1:5500/login.html")
                                // redirect to frontend login page after logout

                                .permitAll()
                        // allow everyone to access logout
                );

        return http.build(); // build and return security configuration
    }

    // connect UserDetailsService + PasswordEncoder
    @Bean
    public DaoAuthenticationProvider authenticationProvider() {
        DaoAuthenticationProvider provider = new DaoAuthenticationProvider();

        provider.setUserDetailsService(userDetailsService);
        // set custom user service (fetch user from DB)

        provider.setPasswordEncoder(passwordEncoder());
        // set password encoder (for matching password)

        return provider; // return configured provider
    }

    @Bean
    public CorsConfigurationSource corsConfigurationSource() {
        CorsConfiguration config = new CorsConfiguration();

        config.setAllowedOrigins(List.of(
                "http://127.0.0.1:5500",
                "http://localhost:5500"
        ));
        // allow frontend URLs

        config.setAllowedMethods(List.of("GET", "POST", "PUT", "DELETE"));
        // allow these HTTP methods

        config.setAllowedHeaders(List.of("*"));
        // allow all headers

        config.setAllowCredentials(true);
        // allow cookies/auth credentials

        UrlBasedCorsConfigurationSource source = new UrlBasedCorsConfigurationSource();
        source.registerCorsConfiguration("/**", config);
        // apply this config to all endpoints

        return source; // return CORS configuration
    }

    @Bean
    public PasswordEncoder passwordEncoder() {
        return new BCryptPasswordEncoder();
        // use BCrypt to hash passwords securely
    }
}