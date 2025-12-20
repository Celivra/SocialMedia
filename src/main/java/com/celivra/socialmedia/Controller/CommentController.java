package com.celivra.socialmedia.Controller;

import com.celivra.socialmedia.Common.Result;
import com.celivra.socialmedia.Dto.PostIdDto;
import com.celivra.socialmedia.Entity.Comment;
import com.celivra.socialmedia.Entity.Post;
import com.celivra.socialmedia.Entity.User;
import com.celivra.socialmedia.Entity.UserProfile;
import com.celivra.socialmedia.Service.CommentService;
import com.celivra.socialmedia.Service.PostService;
import com.celivra.socialmedia.Service.UserProfileService;
import com.celivra.socialmedia.Service.UserService;
import jakarta.servlet.http.HttpSession;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/comment")
public class CommentController {

    @Autowired
    CommentService commentService;
    @Autowired
    private PostService postService;
    @Autowired
    private UserService userService;

    // 发表评论
    @PostMapping("/add")
    public Result<?> add(@RequestBody Comment comment, HttpSession session){
        User user = (User) session.getAttribute("user");
        Post post = postService.findById(comment.getPostId());
        Integer receiverId= userService.findUserById(post.getUserId()).getId();
        if(user == null) return Result.fail("未登录");

        comment.setUserId(user.getId());
        comment.setSender(user.getUsername());
        boolean ok = commentService.add(comment,receiverId);

        return ok ? Result.success("评论成功") : Result.fail("评论失败");
    }

    // 获取评论
    @PostMapping("/list")
    public Result<?> list(@RequestBody PostIdDto postId){
        List<Comment> comments = commentService.getByPostId(postId.getPostId());
        return Result.success(comments);
    }
}
