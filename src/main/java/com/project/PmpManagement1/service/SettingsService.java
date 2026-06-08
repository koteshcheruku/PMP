package com.project.PmpManagement1.service;

import com.project.PmpManagement1.model.logModel;
import com.project.PmpManagement1.model.userModel;
import com.project.PmpManagement1.repo.logRepo;
import com.project.PmpManagement1.repo.userRepo;
import jakarta.servlet.http.HttpSession;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.ui.Model;

import java.util.List;

@Service
public class SettingsService {

    @Autowired
    private userRepo userRepo;

    @Autowired
    private logRepo logRepo;

    @Autowired
    private PasswordEncoder passwordEncoder;

    public String prepareSettingsModel(Model model, userModel sessionUser) {
        userModel existingUser = userRepo.findByUsername(sessionUser.getUsername());

        if (existingUser != null) {
            // Change this to List if findByUserId returns multiple entries
            List<logModel> workedLogs = logRepo.findByUserId(existingUser);
            model.addAttribute("user", existingUser);
            model.addAttribute("workedLogs", workedLogs);
        }
        return "Settings"; // Now returns the view name
    }

    @Transactional
    public String updateSettings(userModel formDetails, HttpSession session, userModel sessionUser) {

        userModel existingUser = userRepo.findById(sessionUser.getId())
                .orElseThrow(() -> new RuntimeException("User not found"));

        existingUser.setFullName(formDetails.getFullName());
        existingUser.setEmailId(formDetails.getEmailId());
        existingUser.setDepartment(formDetails.getDepartment());
        existingUser.setMobileNo(formDetails.getMobileNo());

        userRepo.save(existingUser);
        session.setAttribute("loggedInUser", existingUser);

        return "redirect:/Settings?success"; // Returns the redirect string
    }

    @Transactional
    public String ChangePassword(String currPass,
            String newPass,
            String cnfPass,
            HttpSession session,
            userModel sessionUser) {
        // Fetch fresh user from DB to get the latest hashed password
        userModel dbUser = userRepo.findById(sessionUser.getId())
                .orElseThrow(() -> new RuntimeException("User not found"));
        String oldPass = dbUser.getPassword();
        if (!passwordEncoder.matches(currPass, oldPass)) {
            return "redirect:/Settings?passwordError";
        }
        if (!newPass.equals(cnfPass)) {
            return "redirect:/Settings?newPasswordError";
        }
        dbUser.setPassword(passwordEncoder.encode(newPass));
        userRepo.save(dbUser);
        // Update session with fresh user object
        session.setAttribute("loggedInUser", dbUser);
        return "redirect:/Settings?passwordChanged";
    }
}
