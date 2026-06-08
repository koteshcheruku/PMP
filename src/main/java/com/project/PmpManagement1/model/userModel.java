package com.project.PmpManagement1.model;

import jakarta.persistence.*;
import lombok.*;
import java.util.List;

@Entity
@Getter
@Setter
@ToString
@AllArgsConstructor
@NoArgsConstructor
@Table(name = "user_info")
public class userModel {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;
    @Column(name = "username", nullable = false, unique = true)
    private String username;
    private String fullName;
    private String emailId;
    private String password;
    private long mobileNo;
    private String department;
    @Enumerated(EnumType.STRING)
    @Column(name = "user_role", nullable = false)
    private Role role;
    @OneToMany(mappedBy = "userId") // Links to the 'user' field in logModel
    @ToString.Exclude
    private List<logModel> logs;
    @OneToMany(mappedBy = "userId")
    @ToString.Exclude
    private List<MessageChatModel> msgs;
    @Enumerated(value = EnumType.STRING)
    @Column(name = "in_out")
    private InOut inOut = InOut.OFFLINE;
}
