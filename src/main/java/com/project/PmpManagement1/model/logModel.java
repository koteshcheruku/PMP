package com.project.PmpManagement1.model;

import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDate;
import java.time.LocalTime;

@Entity
@Data
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Table(name = "user_log")
public class logModel {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "log_id")
    private Integer Id;
    @ManyToOne // Many logs belong to one user
    @JoinColumn(name = "id") // This creates the foreign key column
    private userModel userId;
    private String username;
    @Column(name = "start_time")
    private LocalTime startTime;
    @Column(name = "end_time")
    private LocalTime endTime;
    private LocalDate date;
    @Column(name = "worked_time")
    private LocalTime workedTime;
}
