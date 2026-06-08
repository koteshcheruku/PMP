package com.project.PmpManagement1.service;

import com.project.PmpManagement1.model.Role;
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

import java.time.LocalDate;
import java.util.List;

@Service
public class AdminPanelService {
    @Autowired
    private logRepo logRepo;
    @Autowired
    private userRepo userRepo;
    @Autowired
    private PasswordEncoder passwordEncoder;

    public String UpdateUserService(Integer userId, userModel formDetails, HttpSession session) {
        userModel existingUser = userRepo.findById(userId)
                .orElseThrow(() -> new RuntimeException("User not found"));

        existingUser.setFullName(formDetails.getFullName());
        existingUser.setEmailId(formDetails.getEmailId());
        existingUser.setDepartment(formDetails.getDepartment());
        existingUser.setMobileNo(formDetails.getMobileNo());
        existingUser.setRole(formDetails.getRole());

        userRepo.save(existingUser);
        return "redirect:/admin/panel";
    }

    public String ViewAdmin(HttpSession session, Model m) {
        Integer totalUsers = Math.toIntExact(userRepo.count());

        LocalDate dateToday = LocalDate.now();
        List<logModel> recentLogs = logRepo.findAllByDate(dateToday);
        Integer activeToday = Math.toIntExact(recentLogs.stream().count());

        List<logModel> allLogs = logRepo.findAll();

        Integer totalLogs = Math.toIntExact(allLogs.stream().count());

        long adminCount = userRepo.countByRole(Role.ADMIN);

        List<userModel> allUsers = userRepo.findAll();

        m.addAttribute("totalUsers", totalUsers);
        m.addAttribute("activeToday", activeToday);
        m.addAttribute("recentLogs", recentLogs);
        m.addAttribute("allLogs", allLogs);
        m.addAttribute("totalLogs", totalLogs);
        m.addAttribute("adminCount", adminCount);
        m.addAttribute("allUsers", allUsers);

        return "AdminPanel";
    }

    public String DeleteUserService(Integer userId, userModel formDetails, HttpSession session) {
        userModel existingUser = userRepo.findById(userId)
                .orElseThrow(() -> new RuntimeException("User not found"));
        userRepo.delete(existingUser);
        return "redirect:/admin/panel";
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
        session.setAttribute("loggedInUser", dbUser);
        return "redirect:/Settings?passwordChanged";
    }

    @Transactional
    public String forceResetPassword(Integer userId, String newPass, String cnfPass) {
        if (!newPass.equals(cnfPass)) {
            return "redirect:/admin/panel?resetError";
        }
        if (newPass.length() < 6) {
            return "redirect:/admin/panel?resetError";
        }
        userModel user = userRepo.findById(userId)
                .orElseThrow(() -> new RuntimeException("User not found"));
        user.setPassword(passwordEncoder.encode(newPass));
        userRepo.save(user);
        return "redirect:/admin/panel?resetSuccess";
    }
}
