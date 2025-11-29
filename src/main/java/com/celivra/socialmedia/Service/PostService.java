package com.celivra.socialmedia.Service;


import com.celivra.socialmedia.Dto.CreatePostDto;
import com.celivra.socialmedia.Entity.Post;
import com.celivra.socialmedia.Entity.PostMedia;
import com.celivra.socialmedia.Mapper.PostMapper;
import com.celivra.socialmedia.Mapper.PostMediaMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Service
public class PostService {

    @Autowired
    PostMapper postMapper;
    @Autowired
    PostMediaMapper mediaMapper;

    // 发帖
    public int createPost(int userId, CreatePostDto dto) {

        Post post = new Post();
        post.setUserId(userId);
        post.setTitle(dto.getTitle());
        post.setContent(dto.getContent());

        boolean ok = postMapper.createPost(post);
        if (!ok) return 0;

        int postId = post.getId();

        // 保存 media
        if (dto.getMediaList() != null) {
            for (CreatePostDto.MediaItem m : dto.getMediaList()) {
                PostMedia pm = new PostMedia();
                pm.setPostId(postId);
                pm.setMediaUrl(m.getUrl());
                pm.setMediaType(m.getType());
                mediaMapper.insert(pm);
            }
        }

        return postId;
    }

    // 删帖（只能删自己的）
    public boolean deletePost(int postId, int userId) {
        Post post = postMapper.findById(postId);
        if (post == null || post.getUserId() != userId) return false;

        mediaMapper.deleteByPostId(postId);
        return postMapper.deletePost(postId, userId);
    }

    // 帖子详情
    public Map<String, Object> getPostDetail(int postId) {
        Post post = postMapper.findById(postId);
        List<PostMedia> medias = mediaMapper.findByPostId(postId);

        Map<String, Object> map = new HashMap<>();
        map.put("post", post);
        map.put("media", medias);
        return map;
    }
}