package org.example.warehouselogistics.config;

import org.example.warehouselogistics.entity.User;
import org.example.warehouselogistics.repository.UserRepository;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;

@Configuration
@EnableWebSecurity
public class SecurityConfig {

    @Bean
    public SecurityFilterChain filterChain(HttpSecurity http) throws Exception {
        http
                .csrf().and() // Bật CSRF để bảo mật
                .authorizeHttpRequests(auth -> auth
                        // Cho phép truy cập public
                        .requestMatchers("/auth/**", "/css/**", "/js/**").permitAll()
                        // Phân quyền theo role
                        .requestMatchers("/users/**").hasAnyRole("ADMIN","MANAGER")
                        .requestMatchers("/drivers/**").hasAnyRole("ADMIN","DRIVER")
                        .requestMatchers("/warehouses/**").hasAnyRole("ADMIN", "MANAGER")
                        .requestMatchers("/stocks/**").hasAnyRole("ADMIN", "MANAGER")
                        .requestMatchers("/products/**").hasAnyRole("ADMIN", "MANAGER")
                        .requestMatchers("/category/**").hasAnyRole("ADMIN", "MANAGER")
//                        .requestMatchers("/drivers/map").hasAnyRole("ADMIN", "DRIVER")
                        // Tất cả các request khác cần đăng nhập
                        .anyRequest().authenticated()
                )
                .formLogin(form -> form
                        .loginPage("/auth/login")
                        .defaultSuccessUrl("/index", true) // Trang sau khi login thành công
                        .permitAll()
                )
                .logout(logout -> logout
                        .logoutUrl("/auth/logout")
                        .logoutSuccessUrl("/logout-page")
                        .permitAll()
                );
        return http.build();
    }

    @Bean
    public BCryptPasswordEncoder passwordEncoder() {
        return new BCryptPasswordEncoder();
    }

    @Bean
    public UserDetailsService userDetailsService(UserRepository userRepository) {
        return username -> {
            User user = userRepository.findByEmail(username)
                    .orElseThrow(() -> new UsernameNotFoundException("User not found with email: " + username));
            return org.springframework.security.core.userdetails.User
                    .withUsername(user.getEmail())
                    .password(user.getPassword())
                    .roles(user.getRole())
                    .build();
        };
    }
}