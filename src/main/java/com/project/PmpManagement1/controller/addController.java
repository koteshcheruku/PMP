// package com.project.PmpManagement1.controller;

// import jakarta.servlet.http.HttpSession;
// import lombok.RequiredArgsConstructor;
// import org.springframework.beans.factory.annotation.Autowired;
// import org.springframework.stereotype.Controller;
// import org.springframework.web.bind.annotation.*;

// import com.project.PmpManagement1.model.userModel;
// import com.project.PmpManagement1.model.userTime;
// import com.project.PmpManagement1.repo.datesRepo;
// import com.project.PmpManagement1.service.loginService;

// import java.sql.*;
// import java.util.List;

// @Controller
// @RequiredArgsConstructor
// public class addController {
// final String Sqlurl = "jdbc:mysql://localhost:3306/pmpManegement";
// final String Sqluser = "root";
// final String Sqlpass = "1234";
// @Autowired
// private final loginService service;
// @Autowired
// private final datesRepo userTimeRepo;

// @GetMapping("/dashboard")
// public String dashboardPage(HttpSession session) {
// String username = (String) session.getAttribute("username");
// if (username == null)
// return "redirect:/login";

// // 1. Get the User ID
// userModel user = service.findByUsername(username);
// int id = user.getId();

// // 2. Get the list of logs
// List<userTime> dates = service.getByUserId(id);
// // 3. Get the latest log entry (or a new one if list is empty)
// userTime lastLog = dates.isEmpty() ? new userTime() : dates.get(dates.size()
// - 1);
// System.out.println("User ID: " + id);
// System.out.println("Sending " + dates.size() + " records to view as
// 'userLogs'");
// // 4. ADD TO MODEL (Important for Thymeleaf)
// session.setAttribute("logintime", lastLog);
// session.setAttribute("userLogs", dates);
// session.setAttribute("roleid", id);
// session.setAttribute("username", username);
// session.setAttribute("fullname", user.getFullName());
// return "dashboard";
// }

// @GetMapping("/logout")
// public String logout(HttpSession session) {
// session.invalidate();
// return "redirect:/login";
// }

// @RequestMapping("/messages")
// public String messages(HttpSession session) {
// return "messages";
// }

// @RequestMapping("/Settings")
// public String settings(HttpSession session) {
// return "Settings";
// }

// @PostMapping("/dashboard/start-login")
// public void startTime(HttpSession session) {
// long start = (long) session.getAttribute("startTime");
// int id = ((userModel) service.findByUsername((String)
// session.getAttribute("username"))).getId();

// String sql = "INSERT INTO user_time (date, end_time, start_time, user_id) " +
// "VALUES (CURDATE(), NULL, ?, ?) " +
// "ON DUPLICATE KEY UPDATE end_time = COALESCE(end_time, 0) + ?";

// try (Connection con = DriverManager.getConnection(Sqlurl, Sqluser, Sqlpass);
// PreparedStatement pstm = con.prepareStatement(sql)) {
// pstm.setLong(1, start);
// pstm.setInt(2, id);
// pstm.setLong(3, start); // For the UPDATE part
// pstm.executeUpdate();
// } catch (Exception e) {
// e.printStackTrace();
// }
// }

// @PostMapping("/dashboard/stop-logout")
// public String endTime(HttpSession session) {
// long duration = (long) session.getAttribute("endTime");
// int id = ((userModel) service.findByUsername((String)
// session.getAttribute("username"))).getId();

// String sql = "UPDATE user_time SET end_time = COALESCE(end_time, 0) + ? WHERE
// user_id = ?";

// try (Connection con = DriverManager.getConnection(Sqlurl, Sqluser, Sqlpass);
// PreparedStatement pstm = con.prepareStatement(sql)) {
// pstm.setLong(1, duration);
// pstm.setInt(2, id);
// pstm.executeUpdate();
// } catch (Exception e) {
// e.printStackTrace();
// }
// return "redirect:/dashboard";
// }

// // @PostMapping("/dashboard/start-login")
// // @ResponseBody
// // public String startTime(@RequestParam("time") long startMillis,
// HttpSession
// // session) {
// // String username = (String) session.getAttribute("username");
// // userModel user = service.findByUsername(username);
// //
// // // Find today's record for this user
// // userTime record = userTimeRepo.findByUser(user).orElse(new userTime());
// //
// // if (record.getId() == 0) {
// // record.setUser(user);
// // record.setDate(new java.sql.Date(System.currentTimeMillis()));
// // record.setStartTime(new Time(startMillis));
// // } else {
// // // If they start again, we treat the new start as an addition to existing
// // time
// // long currentStart = record.getStartTime().getTime();
// // System.out.println(currentStart);
// // record.setStartTime(new Time(currentStart + startMillis));
// // }
// //
// // userTimeRepo.save(record);
// // return "dashboard";
// // }
// //
// // @PostMapping("/dashboard/stop-logout")
// // @ResponseBody
// // public String endTime(@RequestParam("time") long endMillis, HttpSession
// // session) {
// // userModel user = service.findByUsername((String)
// // session.getAttribute("username"));
// //
// // userTimeRepo.findByUser(user).ifPresent(record -> {
// // // Get existing duration (if any) and add the new end timestamp
// // long currentEnd = (record.getEndTime() == null) ? 0 :
// // record.getEndTime().getTime();
// // System.out.println(currentEnd);
// // record.setEndTime(new Time(currentEnd + endMillis));
// // userTimeRepo.save(record);
// // });
// // return "redirect:/dashboard";
// // }

// }
