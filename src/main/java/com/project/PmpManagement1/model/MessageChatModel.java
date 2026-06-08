package com.project.PmpManagement1.model;

import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Table(name = "message_table")
public class MessageChatModel {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "msg_id")
    private Long id;

    @JsonIgnore
    @ManyToOne
    @JoinColumn(name = "sender_id")
    private userModel userId;

    private String sender;
    private String receiver;
    private String content;
    private String time;
}
