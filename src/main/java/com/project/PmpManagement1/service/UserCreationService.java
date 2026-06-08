package com.project.PmpManagement1.service;

import com.project.PmpManagement1.model.Role;
import com.project.PmpManagement1.model.userModel;
import com.project.PmpManagement1.repo.userRepo;
import jakarta.servlet.http.HttpSession;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.ui.Model;

@Service
public class UserCreationService {
    @Autowired
    private userRepo userRepo;
    @Autowired
    private PasswordEncoder passwordEncoder;

    public String CreateUserService(
            HttpSession session,
            Model m) {
        m.addAttribute("newUser", new userModel());
        m.addAttribute("userList", userRepo.findAll());
        m.addAttribute("activePage", "create-user");
        m.addAttribute("pageTitle", "Create User");
        return "create-user";
    }

    @Transactional
    public String AddUserService(userModel newUser, HttpSession session, Model m) {

        try {
            System.out.println(newUser);
            if (userRepo.existsByUsername(newUser.getUsername())) {
                return "redirect:/admin/create-user?exists-error";
            } else {
                newUser.setRole(Role.USER);
                newUser.setPassword(passwordEncoder.encode(newUser.getPassword()));
                userRepo.save(newUser);
                return "redirect:/admin/create-user?success";
            }

        } catch (Exception e) {
            System.out.println(e);
            return "redirect:/admin/create-user?error";
        }
    }
}
