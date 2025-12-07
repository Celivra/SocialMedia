package com.celivra.socialmedia.Entity;

import lombok.Data;

import java.util.Date;

@Data
public class Message {
    private Integer id;
    private Integer senderId;
    private Integer receiverId;
    private String content;
    private Date createTime;

    public Message() {}

    public Message(Integer sender_id, Integer receiver_id, String content, Date createTime) {
        this.senderId = sender_id;
        this.receiverId = receiver_id;
        this.content = content;
        this.createTime = createTime;
    }

    public Message(Integer id, Integer sender_id, Integer receiver_id, String content, Date createTime) {
        this.id = id;
        this.senderId = sender_id;
        this.receiverId = receiver_id;
        this.content = content;
        this.createTime = createTime;
    }
}
