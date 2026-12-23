package com.boot.springboot_demo_2;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.Customizer;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.provisioning.InMemoryUserDetailsManager;
import org.springframework.security.web.SecurityFilterChain;

@Configuration
@EnableWebSecurity
public class SecurityConfig {

    @Bean
    public SecurityFilterChain filterChain(HttpSecurity http) throws Exception{
        http.csrf(csrf -> csrf.disable())
                .authorizeHttpRequests(auth->auth.
                        requestMatchers("/public").permitAll()
                        .requestMatchers("/private").authenticated()
                        .anyRequest().authenticated()
                );
        http.httpBasic(Customizer.withDefaults()); // you are enabling http authentication (username+password will be sent via request header)
       return http.build();
    }


    @Bean
    public UserDetailsService user(PasswordEncoder encoder){
         UserDetails userDetails = User.builder()
                 .username("ram")
                 .password(encoder.encode("ram@123"))
                 .build();
         return new InMemoryUserDetailsManager(userDetails);
    }

    @Bean
    public BCryptPasswordEncoder encoder(){
        return new BCryptPasswordEncoder();
    }


}









