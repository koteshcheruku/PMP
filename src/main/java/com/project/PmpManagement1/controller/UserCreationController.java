package com.project.PmpManagement1.controller;

import com.project.PmpManagement1.model.userModel;
import com.project.PmpManagement1.service.UserCreationService;
import jakarta.servlet.http.HttpSession;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;

@Controller
@RequestMapping("/admin")
public class UserCreationController {
    @Autowired
    private UserCreationService service;

    @GetMapping("/create-user")
    public String CreateUser(
            // @RequestParam userModel newUser,
            HttpSession session,
            Model m) {
        return service.CreateUserService(
                session,
                m);
    }

    @PostMapping("/create-user")
    public String AddUser(
            @ModelAttribute userModel newUser,
            HttpSession session,
            Model m) {
        return service.AddUserService(
                newUser,
                session,
                m);
    }
}
