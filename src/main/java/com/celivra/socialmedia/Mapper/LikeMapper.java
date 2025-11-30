package com.celivra.socialmedia.Mapper;

import org.apache.ibatis.annotations.Delete;
import org.apache.ibatis.annotations.Insert;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Select;

@Mapper
public interface LikeMapper {

    // 点赞
    @Insert("INSERT INTO post_likes(post_id, user_id) VALUES(#{postId}, #{userId})")
    boolean like(Integer postId, Integer userId);

    // 取消点赞
    @Delete("DELETE FROM post_likes WHERE post_id=#{postId} AND user_id=#{userId}")
    boolean unlike(Integer postId, Integer userId);

    // 判断是否点赞过
    @Select("SELECT COUNT(*) FROM post_likes WHERE post_id=#{postId} AND user_id=#{userId}")
    int isLiked(Integer postId, Integer userId);

    // 获取帖子点赞数量
    @Select("SELECT COUNT(*) FROM post_likes WHERE post_id=#{postId}")
    int countLikes(Integer postId);
}
