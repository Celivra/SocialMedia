package com.celivra.socialmedia.Entity;

import lombok.Data;

import java.util.Date;

@Data
public class Comment {
    private Integer id;
    private Integer postId;
    private Integer userId;
    private String content;
    private Date createTime;

    public Comment(){}
    public Comment(Integer id, Integer postId, Integer userId, String content, Date createTime) {
        this.id = id;
        this.postId = postId;
        this.userId = userId;
        this.content = content;
        this.createTime = createTime;
    }

    public Comment(Integer postId, Integer userId, String content, Date createTime) {
        this.postId = postId;
        this.userId = userId;
        this.content = content;
        this.createTime = createTime;
    }
}
