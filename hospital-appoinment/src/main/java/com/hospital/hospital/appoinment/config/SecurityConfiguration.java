package com.hospital.hospital.appoinment.config;

import com.hospital.hospital.appoinment.service.SecurityService;
import com.hospital.hospital.appoinment.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.config.annotation.authentication.builders.AuthenticationManagerBuilder;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.config.core.GrantedAuthorityDefaults;
import org.springframework.security.core.AuthenticationException;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.provisioning.InMemoryUserDetailsManager;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.core.userdetails.UserDetailsService;

@Configuration
@EnableWebSecurity
public class SecurityConfiguration {
@Autowired
    private SecurityService securityService;
//    @Bean
//    public BCryptPasswordEncoder passwordEncoder(){
//        return new BCryptPasswordEncoder();
//    }
//    @Bean
//    public InMemoryUserDetailsManager inMemoryUserDetailsManager(PasswordEncoder encoder){
//        var admin= User.builder().username("admin").password(encoder.encode("admin123"))
//                .roles("ADMIN").build();
//        return  new InMemoryUserDetailsManager(admin);
//    }
//    @Bean
//    GrantedAuthorityDefaults grantedAuthorityDefaults(){
//        return new GrantedAuthorityDefaults("");
//    }
    @Bean
    public SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception{
        http.csrf(csrf->csrf.disable())
                .authorizeHttpRequests(auth->auth
                        .requestMatchers("/register-page","/register","/login","/home","/register-doctor","/doctor/save").permitAll()
                        .requestMatchers("/my.css","/home.css","/show-prescription.css","/prescription.css","/my.jpg","/patientapproved.css","/login.css","/doctordashboard.css","/patientdashboard.css").permitAll()
                        .requestMatchers("/login-success").authenticated()
                        .requestMatchers("/doctor/dashboard").hasRole("DOCTOR")
                        .requestMatchers("/patient/dashboard").hasRole("PATIENT")
                        .requestMatchers("/admin/dashboard").hasRole("ADMIN")
                        .anyRequest().authenticated())
                .formLogin(form->form.loginPage("/login")
                        .defaultSuccessUrl("/login-success", true)
                        .permitAll()).logout(logout-> logout.logoutUrl("/logout").logoutSuccessUrl("/login?logout").permitAll());
return http.build();
    }
    @Bean
    public AuthenticationManager authenticationManager(HttpSecurity http) throws Exception{
        AuthenticationManagerBuilder authBuilder=
                http.getSharedObject(AuthenticationManagerBuilder.class);
        authBuilder.userDetailsService(new SecurityService()).passwordEncoder(passwordEncoder());
        return authBuilder.build();
    }
    @Bean
    public PasswordEncoder passwordEncoder(){
        return new BCryptPasswordEncoder();
    }

}
