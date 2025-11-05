package com.hospital.hospital.appoinment.service;

import com.hospital.hospital.appoinment.model.User;
import com.hospital.hospital.appoinment.repository.UserReprository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service

public class UserService {
@Autowired
    private UserReprository userReprository;
    public List<User> getUser(){
        return userReprository.findAll();
    }
    public User addUser(User user){
        return userReprository.save(user);
    }


}
