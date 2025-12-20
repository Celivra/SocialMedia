package com.celivra.socialmedia.Service;

import com.celivra.socialmedia.Entity.Comment;
import com.celivra.socialmedia.Mapper.CommentMapper;
import com.celivra.socialmedia.Mapper.NotificationMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Map;

@Service
public class CommentService {

    @Autowired
    CommentMapper commentMapper;
    @Autowired
    NotificationMapper nMapper;

    public boolean add(Comment comment, int receiverId){
        if(receiverId != comment.getUserId()){
            nMapper.insert(receiverId,comment.getUserId(),"COMMENT",comment.getPostId(),comment.getSender()+"评论了你的帖子");
        }
        return commentMapper.add(comment);
    }

    public List<Comment> getByPostId(Integer postId){
        return commentMapper.findByPostId(postId);
    }
}
