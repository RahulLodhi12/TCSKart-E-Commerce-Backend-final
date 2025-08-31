package com.tcsKart.config;

import com.tcsKart.service.AdminDetailsService;
import com.tcsKart.service.AppUserDetailsService;
import com.tcsKart.service.CustomerDetailsService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.config.annotation.authentication.builders.AuthenticationManagerBuilder;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.config.http.SessionCreationPolicy;
import org.springframework.security.crypto.password.NoOpPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.web.authentication.UsernamePasswordAuthenticationFilter;

@EnableWebSecurity
@Configuration
public class SecurityConfig {

    @Autowired
    private AppUserDetailsService appUserDetailsService;

    @Autowired
    private JwtRequestFilter jwtFilter;

    @Bean
    public AuthenticationManager authManager(HttpSecurity http) throws Exception {
        return http.getSharedObject(AuthenticationManagerBuilder.class)
                .userDetailsService(appUserDetailsService)
                .passwordEncoder(passwordEncoder())
                .and().build();
    }

    @Bean
    public SecurityFilterChain filterChain(HttpSecurity http) throws Exception {
        http.csrf().disable()
                .authorizeHttpRequests()
                .requestMatchers("/user/login").permitAll()
                .requestMatchers("/user/register").permitAll()
                .requestMatchers("/product/**").permitAll()  // ✅ Public access to all /product/... routes
                .requestMatchers("/product/admin/**").hasAuthority("ROLE_ADMIN")
                .requestMatchers("/user/admin/**").hasAuthority("ROLE_ADMIN")
                .requestMatchers("/cart/admin/**").hasAuthority("ROLE_ADMIN")
                .requestMatchers("/order/admin/**").hasAuthority("ROLE_ADMIN")
                .requestMatchers("/product/customer/**").hasAuthority("ROLE_CUSTOMER")
                .requestMatchers("/user/customer/**").hasAuthority("ROLE_CUSTOMER")
                .requestMatchers("/cart/customer/**").hasAuthority("ROLE_CUSTOMER")
                .requestMatchers("/order/customer/**").hasAuthority("ROLE_CUSTOMER")
                .anyRequest().authenticated()
                .and()
                .sessionManagement().sessionCreationPolicy(SessionCreationPolicy.STATELESS);

        http.addFilterBefore(jwtFilter, UsernamePasswordAuthenticationFilter.class);
        return http.build();
    }

    @Bean
    public PasswordEncoder passwordEncoder() {
        return NoOpPasswordEncoder.getInstance(); // Use BCrypt in production
    }
}
