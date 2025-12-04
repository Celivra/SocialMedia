package com.celivra.socialmedia.Entity;

import lombok.Data;

import java.util.Date;

@Data
public class Message {
    private Integer id;
    private Integer sender_id;
    private Integer receiver_id;
    private String content;
    private Date createTime;
    private Integer isRead;

    public Message() {}

    public Message(Integer sender_id, Integer receiver_id, String content, Date createTime, Integer isRead) {
        this.sender_id = sender_id;
        this.receiver_id = receiver_id;
        this.content = content;
        this.createTime = createTime;
        this.isRead = isRead;
    }

    public Message(Integer id, Integer sender_id, Integer receiver_id, String content, Date createTime, Integer isRead) {
        this.id = id;
        this.sender_id = sender_id;
        this.receiver_id = receiver_id;
        this.content = content;
        this.createTime = createTime;
        this.isRead = isRead;
    }
}
