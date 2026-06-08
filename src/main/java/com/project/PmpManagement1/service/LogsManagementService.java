package com.project.PmpManagement1.service;

import com.project.PmpManagement1.model.logModel;
import com.project.PmpManagement1.model.userModel;
import com.project.PmpManagement1.repo.logRepo;
import com.project.PmpManagement1.repo.userRepo;
import jakarta.servlet.http.HttpSession;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.ui.Model;

import java.time.LocalTime;
import java.time.format.DateTimeFormatter;
import java.util.List;
import java.util.stream.Collectors;

@Service
public class LogsManagementService {
    @Autowired
    private userRepo userRepo;
    @Autowired
    private logRepo logRepo;

    public void ViewLogs(HttpSession session, userModel sessionUser, Model m) {
        List<logModel> allLogs = logRepo.findByUserId(sessionUser);
        if (!allLogs.isEmpty()) {
            // Only write workedTime if user has at least one log
            LocalTime workedTime = allLogs.get(allLogs.size() - 1).getWorkedTime();
            session.setAttribute("workedTime", workedTime);
        }

        List<logModel> logs = logRepo.findAll();
        m.addAttribute("allLogs", logs);

        // Get unique departments
        List<String> departmets = userRepo.findAll().stream()
                .map(userModel::getDepartment)
                .filter(dept -> dept != null && !dept.isEmpty())
                .distinct()
                .collect(Collectors.toList());
        m.addAttribute("departments", departmets);

        // Get unique dates
        List<String> availableDates = logRepo.findAll().stream()
                .map(log -> log.getDate().format(DateTimeFormatter.ofPattern("dd/MM/yyyy")))
                .distinct()
                .collect(Collectors.toList());
        m.addAttribute("availableDates", availableDates);

        m.addAttribute("activePage", "manage-logs");
        m.addAttribute("pageTitle", "Manage Logs");
    }

    @Transactional
    public void DeleteByLogId(Integer logId) {
        logRepo.deleteById(logId);
    }
}
