package com.hospital.hospital.appoinment.service;

import com.hospital.hospital.appoinment.model.User;
import com.hospital.hospital.appoinment.repository.UserReprository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
public class SecurityService implements UserDetailsService {
    @Autowired
    private UserReprository userReprository;
//    @Autowired
//    private PasswordEncoder passwordEncoder;


    @Override
    public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
                User user=userReprository.findByUsername(username);
                if (user==null)
                    throw new UsernameNotFoundException("user not found");
        return org.springframework.security.core.userdetails.User.builder()
                .username(user.getUsername()).password(user.getPassword())
                .roles(user.getRole()).build();
    }
}
