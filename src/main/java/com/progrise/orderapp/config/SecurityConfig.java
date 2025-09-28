package com.progrise.orderapp.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configurers.AbstractHttpConfigurer;
import org.springframework.security.web.SecurityFilterChain;

@Configuration
public class SecurityConfig {

    @Bean
    public SecurityFilterChain filterChain(HttpSecurity http) throws Exception {
        http
                .csrf(AbstractHttpConfigurer::disable) // CSRFを無効化（開発用）
                .authorizeHttpRequests(auth -> auth
                        .anyRequest().permitAll() // 全てのリクエストを許可
                )
                .formLogin(AbstractHttpConfigurer::disable) // ログインフォーム無効化
                .httpBasic(AbstractHttpConfigurer::disable); // Basic認証も無効化
        return http.build();
    }
}
