package com.example.Security_02.Config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.Customizer;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.provisioning.InMemoryUserDetailsManager;
import org.springframework.security.provisioning.UserDetailsManager;
import org.springframework.security.web.SecurityFilterChain;

@Configuration
@EnableWebSecurity
public class AppSecurityConfigurer {

    //InMemoryauthfilter
    @Bean
   public InMemoryUserDetailsManager inMemoryUserDetailsManager(){
        //user01
        UserDetails userDetails01 = User.withDefaultPasswordEncoder()
                                        .username("akash")
                                        .password("akash@123")
                .build();
        UserDetails userDetails02 = User.withDefaultPasswordEncoder()
                                       .username("raju")
                                       .password("raju@123")
                                       .roles("user").build();
        return new InMemoryUserDetailsManager(userDetails01,userDetails02);

    }
    //security filter
    @Bean
    public SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception {
        http.authorizeHttpRequests(req ->
            req.requestMatchers("/Msg")
                    .permitAll()
                    .anyRequest()
                    .authenticated()).httpBasic(Customizer.withDefaults()).formLogin(Customizer.withDefaults());
        return http.build();
    }
}
