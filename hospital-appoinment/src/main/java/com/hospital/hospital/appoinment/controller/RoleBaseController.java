package com.hospital.hospital.appoinment.controller;

import com.hospital.hospital.appoinment.service.UserService;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.security.config.core.GrantedAuthorityDefaults;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;

import java.io.IOException;

@Controller
public class RoleBaseController {

    @Autowired
    private UserService userService;

    @RequestMapping(value="/login-success",method = {RequestMethod.GET,RequestMethod.POST})
    public void loginRedirect(HttpServletRequest request, HttpServletResponse response) throws IOException{
        Authentication auth= SecurityContextHolder.getContext().getAuthentication();
        String redirectUrl="";

        for(GrantedAuthority authority : auth.getAuthorities()){


            String fullrole = authority.getAuthority();
            String role=fullrole.replace("ROLE_","");

            System.out.print(role);
            if(role.equals("ADMIN")){
                redirectUrl="/admin/dashboard";}
            else if(role.equals("DOCTOR")){
                redirectUrl="/doctor/home";
            }
            else {
                redirectUrl="/patient/home";
            }
        }
        response.sendRedirect(redirectUrl);
    }
}
