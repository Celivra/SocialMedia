package com.celivra.socialmedia.Mapper;

import org.apache.ibatis.annotations.*;
import org.apache.logging.log4j.message.Message;

import java.util.List;
import java.util.Map;

@Mapper
public interface MessageMapper {

    @Insert("INSERT INTO message (sender_id, receiver_id, content) VALUES (#{senderId}, #{receiverId}, #{content})")
    void insertMessage(Integer senderId, Integer receiverId, String content);

    @Select("SELECT * FROM message WHERE (sender_id = #{uid1} AND receiver_id = #{uid2}) OR (sender_id = #{uid2} AND receiver_id = #{uid1}) ORDER BY create_time ASC")
    List<Message> getMessages(Integer uid1, Integer uid2);

    @Update("UPDATE message SET is_read = 1 WHERE receiver_id = #{loginId} AND sender_id = #{fromId}") void markRead(Integer loginId, Integer fromId); @Select("SELECT COUNT(*) FROM message WHERE receiver_id = #{userId} AND is_read = 0")
    Integer getUnreadCount(Integer userId);

    // 获取对话列表（你聊过天的每一个人）
    @Select("""
        SELECT 
            u.id AS userId,
            u.username,
            u.avatar,
            (SELECT content FROM message 
             WHERE 
                 (sender_id = m.sender_id AND receiver_id = m.receiver_id)
                 OR 
                 (sender_id = m.receiver_id AND receiver_id = m.sender_id)
             ORDER BY create_time DESC LIMIT 1) AS lastMessage,
            (SELECT create_time FROM message 
             WHERE 
                 (sender_id = m.sender_id AND receiver_id = m.receiver_id)
                 OR 
                 (sender_id = m.receiver_id AND receiver_id = m.sender_id)
             ORDER BY create_time DESC LIMIT 1) AS lastTime,
            (SELECT COUNT(*) FROM message 
             WHERE receiver_id = #{userId} 
               AND sender_id = u.id 
               AND is_read = 0) AS unreadCount
        FROM message m
        JOIN user u ON (u.id = m.sender_id OR u.id = m.receiver_id)
        WHERE u.id <> #{userId}
          AND (m.sender_id = #{userId} OR m.receiver_id = #{userId})
        GROUP BY u.id
        ORDER BY lastTime DESC
        """)
    List<Map<String, Object>> getConversations(Integer userId);
}
