package com.project.PmpManagement1.controller;

import com.project.PmpManagement1.model.InOut;
import com.project.PmpManagement1.repo.userRepo;
import jakarta.servlet.http.HttpSessionEvent;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;

import com.project.PmpManagement1.service.loginService;

import jakarta.servlet.http.HttpSession;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.context.WebApplicationContext;
import org.springframework.web.context.support.WebApplicationContextUtils;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

@Controller
public class LoginController {
    @Autowired
    private loginService service;

    @RequestMapping("/login")
    public String login(HttpSession session, Model model) {
        // Dashboard
        model.addAttribute("activePage", "dashboard");
        // If an error exists in the session, move it to the model and delete it from
        // session
        if (session.getAttribute("error") != null) {
            model.addAttribute("error", session.getAttribute("error"));
            session.removeAttribute("error");
        }

        return "login";
    }

    @PostMapping("/login/auth")
    public String authenticate(
            @RequestParam(name = "username") String username,
            @RequestParam(name = "password") String userPassword,
            HttpSession session,
            RedirectAttributes ra) {
        username = username.strip();
        if (username.isEmpty() || userPassword.isEmpty()) {
            session.setAttribute("error", "Username and password cannot be empty");
            return "redirect:/login";
        }
        if (service.authenticationService(username, userPassword)) {
            service.SetSession(username, session);
            return "redirect:/dashboard";
        }
        ra.addFlashAttribute("error", "Incorrect username or password");
        return "redirect:/login";

    }

    @RequestMapping("/login?expired")
    public void sessionEndedToOffline(@RequestParam boolean expired, HttpSessionEvent se) {
        String username = (String) se.getSession().getAttribute("username");
        if (expired) {
            WebApplicationContext ac = WebApplicationContextUtils
                    .getWebApplicationContext(se.getSession().getServletContext());
            assert ac != null;
            userRepo repo = ac.getBean(userRepo.class);
            repo.UpdateStatus(InOut.OFFLINE.name(), username);
        }
    }
}