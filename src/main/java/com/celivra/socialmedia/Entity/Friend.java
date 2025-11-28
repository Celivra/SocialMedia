package com.celivra.socialmedia.Entity;

import lombok.Data;

@Data
public class Friend {
    private Integer id;
    private Integer userId;
    private Integer friendId;

    public Friend() { }

    public Friend(Integer userId, Integer friendId) {
        this.userId = userId;
        this.friendId = friendId;
    }

    public Friend(Integer id, Integer userId, Integer friendId) {
        this.id = id;
        this.userId = userId;
        this.friendId = friendId;
    }
}
