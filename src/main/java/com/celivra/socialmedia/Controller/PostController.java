package com.celivra.socialmedia.Controller;

import com.celivra.socialmedia.Common.Result;
import com.celivra.socialmedia.Dto.PostIdDto;
import com.celivra.socialmedia.Entity.Post;
import com.celivra.socialmedia.Entity.User;
import com.celivra.socialmedia.Service.PostService;
import jakarta.servlet.http.HttpSession;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/post")
public class PostController {

    @Autowired
    PostService postService;

    // 发帖
    @PostMapping("/create")
    public Result<?> createPost(@RequestBody Post post, HttpSession session) {
        User user = (User) session.getAttribute("user");
        post.setUserId(user.getId());

        boolean ok = postService.createPost(post);
        return ok ? Result.success("发帖成功") : Result.fail("服务器错误");
    }

    // 删除帖子
    @PostMapping("/delete")
    public Result<?> deletePost(@RequestBody PostIdDto postId, HttpSession session) {
        User user = (User) session.getAttribute("user");

        boolean ok = postService.deletePost(user.getId(), postId.getPostId());
        if (!ok) return Result.fail("删除失败，只能删除自己的帖子");
        return Result.success("删除成功");
    }

    // 帖子详情
    @GetMapping("/detail")
    public Result<?> postDetail(@RequestParam PostIdDto postId) {
        Post post = postService.getPostDetail(postId.getPostId());
        if (post == null) return Result.fail("帖子不存在");

        return Result.success(post);
    }
}
