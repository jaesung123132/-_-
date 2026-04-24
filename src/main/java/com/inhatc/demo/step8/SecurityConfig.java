package com.inhatc.demo.step8;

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
  SecurityFilterChain filterChain(HttpSecurity http) throws Exception {
    http
      .authorizeHttpRequests(auth -> auth
        .requestMatchers("/user/login", "/user/signup").permitAll()
        .requestMatchers("/h2-console/**").permitAll()
        .requestMatchers("/style.css", "/bootstrap.min.css").permitAll()
        .anyRequest().authenticated()
      )
      .formLogin(form -> form
        .loginPage("/user/login")
        .defaultSuccessUrl("/question/list")
      )
      .logout(logout -> logout
        .logoutUrl("/user/logout")
        .logoutSuccessUrl("/user/login")
        .invalidateHttpSession(true)
      )
      .csrf(csrf -> csrf
        .ignoringRequestMatchers("/h2-console/**")
      )
      .headers(headers -> headers
        .frameOptions(frame -> frame.sameOrigin())
      );
    return http.build();
  }

  @Bean
  PasswordEncoder passwordEncoder() {
    return new BCryptPasswordEncoder();
  }
}
