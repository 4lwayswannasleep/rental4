package com.vladislav.rental.config;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.authentication.dao.DaoAuthenticationProvider;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.config.http.SessionCreationPolicy;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;

import com.vladislav.rental.service.CustomUserDetailsService;
import com.vladislav.rental.web.AuditFilter;

@Configuration
@EnableWebSecurity
public class SecurityConfig {

    @Autowired
    private CustomUserDetailsService userDetailsService;

    @Autowired
    private AuditFilter auditFilter;

    @Bean
    public SecurityFilterChain filterChain(HttpSecurity http) throws Exception {
        http
            .authorizeRequests()
                // публичные ресурсы
                .antMatchers("/login", "/register", "/css/**", "/js/**", "/swagger-ui/**", "/v3/api-docs/**").permitAll()
                // write операции разрешаем только админам
                .antMatchers(org.springframework.http.HttpMethod.POST, "/**").hasRole("ADMIN")
                .antMatchers(org.springframework.http.HttpMethod.PUT, "/**").hasRole("ADMIN")
                .antMatchers(org.springframework.http.HttpMethod.DELETE, "/**").hasRole("ADMIN")
                // все остальные запросы — для аутентифицированных пользователей
                .anyRequest().authenticated()
            .and()
.formLogin()
    .loginPage("/login")
    .loginProcessingUrl("/login") // <--- добавь эту строку!
    .defaultSuccessUrl("/swagger-ui/index.html", true)
    .permitAll();


        // добавляем фильтр аудита после аутентификации
        http.addFilterAfter(auditFilter, org.springframework.security.web.authentication.UsernamePasswordAuthenticationFilter.class);
        http.sessionManagement().sessionCreationPolicy(SessionCreationPolicy.ALWAYS);

        return http.build();
    }

    @Bean
    public DaoAuthenticationProvider authProvider(PasswordEncoder encoder) {
        DaoAuthenticationProvider authProvider = new DaoAuthenticationProvider();
        authProvider.setUserDetailsService(userDetailsService);
        authProvider.setPasswordEncoder(encoder);
        return authProvider;
    }

    @Bean
    public PasswordEncoder passwordEncoder() {
        return new BCryptPasswordEncoder();
    }
}
