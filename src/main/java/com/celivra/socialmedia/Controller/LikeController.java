package com.celivra.socialmedia.Controller;

import com.celivra.socialmedia.Common.Result;
import com.celivra.socialmedia.Dto.PostIdDto;
import com.celivra.socialmedia.Entity.User;
import com.celivra.socialmedia.Service.LikeService;

import jakarta.servlet.http.HttpSession;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/like")
public class LikeController {

    @Autowired
    LikeService likeService;

    // 点赞 / 取消点赞
    @PostMapping("/toggle")
    public Result<?> toggle(@RequestBody PostIdDto postId, HttpSession session){
        User user = (User) session.getAttribute("user");
        if(user == null) return Result.fail("未登录");

        boolean ok = likeService.toggleLike(postId.getPostId(), user.getId());
        return ok ? Result.success("操作成功") : Result.fail("操作失败");
    }

    // 获取帖子点赞数量
    @PostMapping("/count")
    public Result<?> count(@RequestBody PostIdDto postId){
        int count = likeService.getLikeCount(postId.getPostId());
        return Result.success(count);
    }

    // 当前用户是否点赞（做前端显示用）
    @PostMapping("/isLiked")
    public Result<?> isLiked(@RequestBody PostIdDto postId, HttpSession session){
        User user = (User) session.getAttribute("user");
        if(user == null) return Result.success(false);

        return Result.success(likeService.isLiked(postId.getPostId(), user.getId()));
    }
}
