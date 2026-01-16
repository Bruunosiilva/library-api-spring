package com.brunopereira.library.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.http.HttpMethod;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.config.annotation.web.configurers.AbstractHttpConfigurer;
import org.springframework.security.web.SecurityFilterChain;

import static org.springframework.security.config.Customizer.withDefaults;

@Configuration
@EnableWebSecurity
public class SecurityConfig {

    @Bean
    public SecurityFilterChain filterChain(HttpSecurity http) throws Exception {
        http
                .csrf(AbstractHttpConfigurer::disable) // Desabilitado para facilitar testes em APIs REST
                .authorizeHttpRequests(auth -> auth
                        // 1. Permitir que qualquer um veja a lista de livros (GET)
                        .requestMatchers(HttpMethod.GET, "/api/livros/**").permitAll()

                        // 2. Exigir autenticação para deletar ou cadastrar
                        .requestMatchers(HttpMethod.POST, "/api/livros/**").authenticated()
                        .requestMatchers(HttpMethod.DELETE, "/api/livros/**").authenticated()

                        // 3. Qualquer outra requisição precisa de login
                        .anyRequest().authenticated()
                )
                .httpBasic(withDefaults()); // Usa o login básico do navegador/Postman para testar

        return http.build();
    }
}