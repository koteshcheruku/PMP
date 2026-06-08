package com.project.PmpManagement1.controller;

import com.project.PmpManagement1.model.userModel;
import com.project.PmpManagement1.service.AdminPanelService;
import jakarta.servlet.http.HttpSession;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/admin/panel")
public class AdminController {
    @Autowired
    private AdminPanelService service;

    @RequestMapping
    public String admin(HttpSession session, Model m) {
        m.addAttribute("activePage", "admin-panel");
        m.addAttribute("pageTitle", "Admin Panel");
        return service.ViewAdmin(session, m);
    }

    @PostMapping("/delete-user")
    public String DeleteUser(
            @RequestParam(name = "userId") Integer userId,
            @ModelAttribute userModel formDetails,
            HttpSession session) {
        return service.DeleteUserService(userId, formDetails, session);
    }

    @PostMapping("/update-user")
    public String UpdateUser(
            @RequestParam(name = "userId") Integer userId,
            @ModelAttribute userModel formDetails,
            HttpSession session) {
        return service.UpdateUserService(userId, formDetails, session);
    }

    @PostMapping("/force-reset-password")
    public String ForceResetPassword(
            @RequestParam(name = "userId") Integer userId,
            @RequestParam(name = "newPassword") String newPass,
            @RequestParam(name = "confirmPassword") String cnfPass,
            HttpSession session) {
        return service.forceResetPassword(userId, newPass, cnfPass);
    }

    @PostMapping("/settings/change-password")
    public String ChangePassword(@RequestParam(name = "currentPassword") String currPass,
            @RequestParam(name = "newPassword") String newPass,
            @RequestParam(name = "confirmPassword") String cnfPass,
            HttpSession session,
            userModel formDetails) {
        userModel sessionUser = (userModel) session.getAttribute("loggedInUser");
        return service.ChangePassword(currPass, newPass, cnfPass, session, sessionUser);
    }
}
