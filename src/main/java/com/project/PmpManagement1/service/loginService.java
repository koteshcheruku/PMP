package com.project.PmpManagement1.service;

import com.project.PmpManagement1.model.InOut;
import com.project.PmpManagement1.model.userModel;
import jakarta.servlet.http.HttpSession;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import com.project.PmpManagement1.repo.userRepo;

@Service
@RequiredArgsConstructor
public class loginService {
    @Autowired
    private userRepo userRepo;

    @Autowired
    private PasswordEncoder passwordEncoder;

    public boolean authenticationService(String username, String userPassword) {
        String password = userRepo.findPasswordByUsername(username);
        // userModel user = userRepo.findByUsername(username);
        // if(user.getRole() == Role.ADMIN)
        // return userPassword.equals(password);
        // else
        return password != null && passwordEncoder.matches(userPassword, password);

    }

    public void SetSession(String username, HttpSession session) {
        userRepo.UpdateStatus(InOut.ONLINE.name(), username);
        userModel user = userRepo.findByUsername(username);
        session.setAttribute("username", username);
        session.setAttribute("loggedInUser", user);
        session.setAttribute("fullname", user.getFullName());
        session.setAttribute("role", user.getRole().name());
        session.setAttribute("userId", user.getId());
    }
}
