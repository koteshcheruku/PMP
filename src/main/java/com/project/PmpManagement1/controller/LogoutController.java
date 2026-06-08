package com.project.PmpManagement1.controller;

import com.project.PmpManagement1.model.InOut;
import com.project.PmpManagement1.repo.userRepo;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpSession;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestMapping;

@Controller
public class LogoutController {

    @Autowired
    private userRepo repo;

    @RequestMapping("/logout")
    public String logout(HttpServletRequest request) {
        HttpSession session = request.getSession(false);
        if (session != null) {
            String username = (String) session.getAttribute("username");
            if (username != null) {
                repo.UpdateStatus(InOut.OFFLINE.name(), username);
            }
            session.invalidate();
        }
        return "redirect:/login";
    }
}
