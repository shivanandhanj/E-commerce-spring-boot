package com.example.Security;
import com.example.SpringBasics.ModelRepository;

import javax.swing.Spring;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.http.HttpMethod;
import org.springframework.security.authentication.AuthenticationProvider;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.provisioning.InMemoryUserDetailsManager;
import org.springframework.security.web.SecurityFilterChain;

import org.springframework.security.authentication.dao.DaoAuthenticationProvider;
import com.example.Services.CustomUserServiceDetails;

@Configuration
@EnableWebSecurity
public class SecurityConfig {
    @Autowired
    private final ModelRepository modelRepository;
    public SecurityConfig(ModelRepository modelRepository) {
        System.out.println("🔐 SecurityConfig loaded!");
        this.modelRepository = modelRepository;
    }

    @Bean
    public SecurityFilterChain securityFilterChain(HttpSecurity http,UserDetailsService userDetailsService) throws Exception {
        http
           
            .authorizeHttpRequests((requests) -> requests
                .requestMatchers(HttpMethod.POST, "/api/users").permitAll()
                .requestMatchers("/home/**", "/favicon.ico", "/login", "/css/**", "/js/**").permitAll()
                .requestMatchers("/api/users/**").authenticated()
                .anyRequest().authenticated()
            )
            .formLogin((form) -> form
               
                .defaultSuccessUrl("/home", true)
                .failureUrl("/login?error=true")
                .permitAll()
            )
            .logout((logout) -> logout
                .logoutSuccessUrl("/login?logout=true")
                .permitAll()
            ).csrf(csrf->csrf.disable());
        return http.build();
    }

    @Bean

    
    public UserDetailsService userDetailsService() {
        // UserDetails user = User.builder()
        //     .username("shiva")
        //     .password(passwordEncoder().encode("shiva123"))
        //     .roles("USER")
        //     .build();
        //   System.out.println("✅ User 'shiva' registered with password: " + user.getPassword());

            
        // UserDetails admin = User.builder()
        //     .username("admin")
        //     .password(passwordEncoder().encode("admin123"))
        //     .roles("ADMIN")
        //     .build();

        // return new InMemoryUserDetailsManager(user, admin);

        return new CustomUserServiceDetails(modelRepository);
    }
    
   @Bean
public DaoAuthenticationProvider authenticationProvider() {
    DaoAuthenticationProvider provider = new DaoAuthenticationProvider();
    provider.setUserDetailsService(userDetailsService());
    provider.setPasswordEncoder(passwordEncoder());
    return provider;
}


    @Bean
    public PasswordEncoder passwordEncoder() {
        return new BCryptPasswordEncoder();
    }
}