package com.celivra.socialmedia.Service;

import com.celivra.socialmedia.Entity.User;
import com.celivra.socialmedia.Entity.UserProfile;
import com.celivra.socialmedia.Mapper.FriendMapper;
import com.celivra.socialmedia.Mapper.UserMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class FriendService {

    @Autowired
    FriendMapper friendMapper;

    @Autowired
    UserMapper userMapper;

    // 添加好友
    //1 = success ,2 = user not exist ,3 = can't add yourself ,4 = already friend ,0 = db error
    public int addFriend(Integer userId, Integer friendId) {

        // 不能加不存在的用户
        if (userMapper.findById(friendId) == null)
            return 2;

        // 自己不能加自己
        if (userId.equals(friendId))
            return 3;

        // 重复添加
        if (friendMapper.findRelation(userId, friendId) != null)
            return 4;

        // 添加成功
        return friendMapper.addFriend(userId, friendId) > 0 ? 1 : 0;
    }

    // 删除好友
    public boolean deleteFriend(Integer userId, Integer friendId) {
        friendMapper.deleteFriend(userId, friendId);
        friendMapper.deleteFriend(friendId, userId); // 双向删除
        return true;
    }

    // 好友列表
    public List<UserProfile> findFriends(Integer userId){
        return friendMapper.findFriends(userId);
    }
}
