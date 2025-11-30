package com.celivra.socialmedia.Entity;

import lombok.Data;

import java.util.Date;

@Data
public class Like {
    private Integer id;
    private Integer postId;
    private Integer userId;
    private Date createTime;

    public Like() { }

    public Like(Integer postId, Integer userId, Date createTime) {
        this.postId = postId;
        this.userId = userId;
        this.createTime = createTime;
    }

    public Like(Integer id, Integer postId, Integer userId, Date createTime) {
        this.id = id;
        this.postId = postId;
        this.userId = userId;
        this.createTime = createTime;
    }
}
