package com.celivra.socialmedia.Entity;

import lombok.Data;

@Data
public class UserProfile {
    private Integer id;        // 与 user.id 一致
    private String nickname;
    private String avatarUrl;
    private String bio;
    private Integer sex;
    private String birthday;
}