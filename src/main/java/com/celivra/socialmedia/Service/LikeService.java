package com.celivra.socialmedia.Service;

import com.celivra.socialmedia.Mapper.LikeMapper;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class LikeService {

    @Autowired
    LikeMapper likeMapper;

    // 点赞或取消赞
    public boolean toggleLike(Integer postId, Integer userId){
        if(likeMapper.isLiked(postId, userId) > 0){
            return likeMapper.unlike(postId, userId); // 已点赞 → 取消点赞
        } else {
            return likeMapper.like(postId, userId);   // 未点赞 → 点赞
        }
    }

    // 获取点赞数
    public int getLikeCount(Integer postId){
        return likeMapper.countLikes(postId);
    }

    // 是否点赞
    public boolean isLiked(Integer postId, Integer userId){
        return likeMapper.isLiked(postId, userId) > 0;
    }
}
