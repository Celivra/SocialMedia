package com.celivra.socialmedia.Mapper;

import com.celivra.socialmedia.Entity.Friend;
import com.celivra.socialmedia.Entity.User;
import com.celivra.socialmedia.Entity.UserProfile;
import org.apache.ibatis.annotations.*;

import java.util.List;

@Mapper
public interface FriendMapper {

    @Insert("INSERT INTO friend(user_id, friend_id) VALUES(#{userId}, #{friendId})")
    int addFriend(Integer userId, Integer friendId);

    @Delete("DELETE FROM friend WHERE user_id = #{userId} AND friend_id = #{friendId}")
    int deleteFriend(Integer userId, Integer friendId);

    @Select("""
        SELECT u.* FROM friend f
        JOIN user_profile u ON f.friend_id = u.id WHERE f.user_id = #{userId}
    """)
    List<UserProfile> findFriends(Integer userId);

    @Select("""
        SELECT * FROM friend 
        WHERE user_id = #{userId} AND friend_id = #{friendId}
    """)
    Friend findRelation(Integer userId, Integer friendId);

}
