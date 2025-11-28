package com.celivra.socialmedia.Mapper;

import com.celivra.socialmedia.Entity.Post;
import org.apache.ibatis.annotations.*;

@Mapper
public interface PostMapper {

    @Insert("INSERT INTO post(user_id, title, content) " +
            "VALUES(#{userId}, #{title}, #{content})")
    boolean createPost(Post post);

    @Delete("DELETE FROM post WHERE id = #{postId} AND user_id = #{userId}")
    boolean deletePost(int postId, int userId);

    @Select("SELECT * FROM post WHERE id = #{postId}")
    Post findById(int postId);
}
