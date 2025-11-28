package com.celivra.socialmedia.Service;


import com.celivra.socialmedia.Entity.Post;
import com.celivra.socialmedia.Mapper.PostMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class PostService {

    @Autowired
    PostMapper postMapper;

    // 发帖
    public boolean createPost(Post post) {
        return postMapper.createPost(post);
    }

    // 删帖（只能删自己的）
    public boolean deletePost(int userId, int postId) {
        return postMapper.deletePost(postId, userId);
    }

    // 帖子详情
    public Post getPostDetail(int postId) {
        return postMapper.findById(postId);
    }
}