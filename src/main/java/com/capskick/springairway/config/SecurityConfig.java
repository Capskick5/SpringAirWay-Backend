package com.capskick.springairway.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;

@Configuration
@EnableWebSecurity
public class SecurityConfig {

    @Bean
    public PasswordEncoder passwordEncoder() {
        // Dùng để mã hóa mật khẩu (123456 -> $2a$10$...)
        return new BCryptPasswordEncoder();
    }

    @Bean
    public SecurityFilterChain filterChain(HttpSecurity http) throws Exception {
        http
                .csrf(csrf -> csrf.disable()) // Tắt CSRF vì ta dùng API
                .authorizeHttpRequests(auth -> auth
                        // CHO PHÉP truy cập tự do vào các API này:
                        .requestMatchers("/api/airports/**").permitAll()
                        .requestMatchers("/api/auth/**").permitAll()
                        .requestMatchers("/api/flights/**").permitAll()
                        .requestMatchers("/error").permitAll()

                        // TẤT CẢ các API khác bắt buộc phải có Token mới được vào
                        .anyRequest().authenticated()
                );

        return http.build();
    }
}