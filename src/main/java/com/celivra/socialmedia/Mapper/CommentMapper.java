package com.celivra.socialmedia.Mapper;

import com.celivra.socialmedia.Entity.Comment;

import org.apache.ibatis.annotations.Delete;
import org.apache.ibatis.annotations.Insert;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Select;

import java.util.List;

@Mapper
public interface CommentMapper {

    @Insert("INSERT INTO comments(post_id, user_id, sender, content) VALUES(#{postId}, #{userId},#{sender}, #{content})")
    boolean add(Comment comment);

    @Delete("DELETE FROM comments WHERE post_id = #{postId} AND user_id = #{userId}")
    boolean delete(int postId, int userId);

    @Select("SELECT * FROM comments WHERE post_id = #{postId} ORDER BY create_time ASC")
    List<Comment> findByPostId(Integer postId);
}
