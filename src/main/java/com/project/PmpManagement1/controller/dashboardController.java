package com.project.PmpManagement1.controller;

import com.project.PmpManagement1.service.dashboardService;
import jakarta.servlet.http.HttpSession;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;

@Controller
public class dashboardController {
    @Autowired
    private dashboardService service;

    @GetMapping("/dashboard")
    public String showDashboard(HttpSession session) {
        service.ReturnUserLog(session);
        return "dashboard";
    }

    @PostMapping("/dashboard/start-login")
    @ResponseBody
    public ResponseEntity<String> startLogin(
            @RequestParam Long time,
            HttpSession session) {
        service.SetStartTime(time, session);
        // Optional: Log the start time in your backend here
        return ResponseEntity.ok("Session Started");
    }

    @PostMapping("/dashboard/stop-login")
    @ResponseBody
    public ResponseEntity<String> getStartTime(
            @RequestParam("start") Long start,
            @RequestParam("end") Long end,
            HttpSession session) {
        if (session.getAttribute("username") == null) {
            return ResponseEntity.status(401).body("Unauthorized");
        }
        service.updateTime(start, end, session);
        return ResponseEntity.ok("Log Updated Successfully");
    }
}
