package com.celivra.socialmedia.Service;

import com.celivra.socialmedia.Entity.Comment;
import com.celivra.socialmedia.Mapper.CommentMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Map;

@Service
public class CommentService {

    @Autowired
    CommentMapper commentMapper;

    public boolean add(Comment comment){
        return commentMapper.add(comment);
    }

    public List<Comment> getByPostId(Integer postId){
        return commentMapper.findByPostId(postId);
    }
}
