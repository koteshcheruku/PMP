package com.project.PmpManagement1.service;

import com.project.PmpManagement1.model.MessageChatModel;
import com.project.PmpManagement1.repo.MsgRepo;
import com.project.PmpManagement1.repo.userRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.ui.Model;

import java.util.List;

@Service
public class MessageService {
    @Autowired
    private userRepo userRepo;
    @Autowired
    private MsgRepo msgRepo;
    public void sendUsernames(Model m) {
        m.addAttribute("users",userRepo.findAllUsernames());
    }

    public void SaveMessages(MessageChatModel message) {
//        MessageChatModel conv = new MessageChatModel();
//        conv.setTime(message.getTime());
//        conv.setContent(message.getContent());
//        conv.setSender(message.getSender());
//        conv.setReceiver(message.getReceiver());
        try{
            msgRepo.save(message);
        }catch (Exception e){
            e.printStackTrace();
        }
    }

    public List<MessageChatModel> getChatHistoryService(String user1, String user2) {
        return msgRepo.findBySenderAndReceiverOrReceiverAndSenderOrderByIdAsc(
                user1, user2, user1, user2);
    }
}
