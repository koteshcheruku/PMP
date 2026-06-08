package com.project.PmpManagement1.controller;

import com.project.PmpManagement1.model.userModel;
import com.project.PmpManagement1.service.LogsManagementService;
import jakarta.servlet.http.HttpSession;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;

@Controller
@RequestMapping("/admin/logs")
public class LogsManagementController {

    @Autowired
    private LogsManagementService service;

    @GetMapping
    public String logs(HttpSession session, Model m){
        // Manage Logs
        m.addAttribute("activePage", "manage-logs");
        userModel sessionUser = (userModel) session.getAttribute("loggedInUser");
        if (sessionUser == null) return "redirect:/login";
        service.ViewLogs(session,sessionUser,m);
        return "manage-logs";
    }
    @PostMapping("/delete")
    public String DeleteLog(@RequestParam("logId") Integer logId){
        service.DeleteByLogId(logId);
        return "redirect:/admin/logs";
    }
}

