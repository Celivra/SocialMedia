package com.celivra.socialmedia.Service;

import com.celivra.socialmedia.Entity.Message;
import com.celivra.socialmedia.Entity.UserProfile;
import com.celivra.socialmedia.Mapper.MessageMapper;
import com.celivra.socialmedia.Mapper.NotificationMapper;
import com.celivra.socialmedia.Mapper.UserProfileMapper;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Map;

@Service
public class MessageService {

    @Autowired
    MessageMapper messageMapper;
    @Autowired
    NotificationMapper notificationMapper;
    @Autowired
    UserProfileMapper userProfileMapper;

    public void send(Integer senderId, Integer receiverId, String content) {
        UserProfile sender = userProfileMapper.findById(senderId);
        String notifyContent = sender.getNickname()+":"+content;
        notificationMapper.insert(receiverId, senderId, "MESSAGE", null, notifyContent);
        messageMapper.insertMessage(senderId, receiverId, content);
    }

    public List<Message> getMessages(Integer uid1, Integer uid2) {
        return messageMapper.getMessages(uid1, uid2);
    }

    public List<Map<String, Object>> getConversations(Integer userId) {
        return messageMapper.getConversations(userId);
    }
}
