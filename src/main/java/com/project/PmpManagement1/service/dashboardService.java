package com.project.PmpManagement1.service;

import com.project.PmpManagement1.model.logModel;
import com.project.PmpManagement1.model.userModel;
import com.project.PmpManagement1.repo.logRepo;
import jakarta.servlet.http.HttpSession;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.Instant;
import java.time.LocalDate;
import java.time.LocalTime;
import java.time.ZoneId;
import java.util.List;
import java.util.Optional;

@Service
public class dashboardService {
    @Autowired
    private logRepo logRepo;

    @Transactional
    public void updateTime(
            Long start,
            Long end,
            HttpSession session) {
        String username = (String) session.getAttribute("username");
        System.out.println("-->" + username);

        userModel user = (userModel) session.getAttribute("loggedInUser");

        if (start == null || end == null) {
            throw new RuntimeException("Invalid timestamps: time=" + start + ", end=" + end);
        }
        LocalDate date = LocalDate.now(ZoneId.of("Asia/Kolkata"));

        // Convert check-out timestamp to LocalTime (Asia/Kolkata)
        LocalTime checkoutTime = Instant.ofEpochMilli(end)
                .atZone(ZoneId.of("Asia/Kolkata"))
                .toLocalTime()
                .withNano(0);

        // Calculate duration: (end - start) / 1000 = seconds
        long durationSeconds = (end - start) / 1000;

        // Convert seconds to HH:MM:SS format
        long hours = durationSeconds / 3600;
        long minutes = (durationSeconds % 3600) / 60;
        long seconds = durationSeconds % 60;

        LocalTime workedTime = LocalTime.of(
                (int) (hours % 24), // Handle case where duration > 24 hours
                (int) minutes,
                (int) seconds);
        Optional<logModel> log = logRepo.findFirstByUserIdAndDate(user, date);
        // Record exists -> Update it (even if it's today!)
        if (log.isPresent()) {
            logModel existingLog = log.get();
            LocalTime existingWorkedTime = existingLog.getWorkedTime();
            if (existingWorkedTime == null) {
                existingWorkedTime = LocalTime.of(0, 0, 0);
            }
            LocalTime newTime = existingWorkedTime
                    .plusHours(workedTime.getHour()).plusMinutes(workedTime.getMinute())
                    .plusSeconds(workedTime.getSecond());
            logRepo.updateTotalTimeEndTime(checkoutTime, newTime, username, date);
            System.out.println("UpdateD workedTime " + newTime);
        } else {
            throw new RuntimeException("No log entry found for user " + username + " on date " + date);
        }

    }

    public void ReturnUserLog(HttpSession session) {
        userModel sessionUser = (userModel) session.getAttribute("loggedInUser");
        if (sessionUser != null) {
            List<logModel> userRecords = logRepo.findByUserIdOrderByDateDesc(sessionUser);
            session.setAttribute("table", userRecords);
            session.setAttribute("fullname", sessionUser.getFullName());
        }
    }

    @Transactional
    public void SetStartTime(Long time, HttpSession session) {
        if (time == null) {
            throw new RuntimeException("Invalid timestamp: time is null");
        }
        LocalTime startTime = Instant.ofEpochMilli(time)
                .atZone(ZoneId.of("Asia/Kolkata"))
                .toLocalTime()
                .withNano(0);
        userModel user = (userModel) session.getAttribute("loggedInUser");
        LocalDate date = LocalDate.now();
        Optional<logModel> existingLog = logRepo.findFirstByUserIdAndDate(user, date);

        if (existingLog.isPresent()) {

            // logRepo.UpdateStatus(InOut.OFFLINE,username,date);
            System.out.println("Log already exists for today. Skipping creation.");
            return; // Exit if already started
        }

        // Nothing found -> New entry
        logModel log = new logModel();
        log.setStartTime(startTime);
        log.setUserId(user);
        log.setUsername(user.getUsername());
        log.setDate(date);
        logRepo.save(log);
        System.out.println("CreateD");

    }
}
