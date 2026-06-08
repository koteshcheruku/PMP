package com.project.PmpManagement1.controller;

import com.project.PmpManagement1.model.userModel;
import com.project.PmpManagement1.service.SettingsService;
import jakarta.servlet.http.HttpSession;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;

@Controller
public class SettingsController {

    @Autowired // Essential to prevent NullPointerException
    private SettingsService service;

    @RequestMapping("/Settings")
    public String settings(HttpSession session, Model model) {
        userModel sessionUser = (userModel) session.getAttribute("loggedInUser");
        // Settings
        model.addAttribute("activePage", "settings");
        // Now this works because the service returns "Settings"
        return service.prepareSettingsModel(model, sessionUser);
    }


    @PostMapping("/settings/update")
    public String updateSettings(@ModelAttribute userModel formDetails, HttpSession session) {
        userModel sessionUser = (userModel) session.getAttribute("loggedInUser");
        return service.updateSettings(formDetails, session,sessionUser);
    }
    @PostMapping("/settings/change-password")
    public String ChangePassword(@RequestParam(name="currentPassword") String currPass,
                                 @RequestParam(name = "newPassword") String newPass,
                                 @RequestParam(name = "confirmPassword")String cnfPass,
                                 HttpSession session,
                                 userModel formDetails
    ){
        userModel sessionUser = (userModel) session.getAttribute("loggedInUser");
        return service.ChangePassword(currPass,newPass,cnfPass,session,sessionUser);
    }
}
