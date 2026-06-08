package com.project.PmpManagement1.repo;

import com.project.PmpManagement1.model.MessageChatModel;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface MsgRepo extends JpaRepository<MessageChatModel,Integer> {
    List<MessageChatModel> findBySenderAndReceiverOrReceiverAndSenderOrderByIdAsc(
            String sender, String receiver,
            String receiver2, String sender2
    );
}
