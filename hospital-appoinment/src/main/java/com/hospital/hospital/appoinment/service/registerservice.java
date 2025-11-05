package com.hospital.hospital.appoinment.service;

import com.hospital.hospital.appoinment.model.User;
import com.hospital.hospital.appoinment.repository.UserReprository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
@Configuration
public class registerservice {
    @Autowired
    private UserReprository userReprository;
    @Autowired
    private PasswordEncoder passwordEncoder;



    public void registerDoctor(String username,String password,String role){
            User user = new User();
            user.setUsername(username);
            user.setPassword(passwordEncoder.encode(password));
            user.setRole(role);
            userReprository.save(user);
            System.out.println("user saved"+username);


    }

}
