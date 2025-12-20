package com.celivra.socialmedia.Controller;

import com.celivra.socialmedia.Common.Result;
import com.celivra.socialmedia.Dto.FriendIdDto;
import com.celivra.socialmedia.Entity.User;
import com.celivra.socialmedia.Service.FriendService;

import jakarta.servlet.http.HttpSession;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/friend")
public class FriendController {

    @Autowired
    FriendService friendService;

    // 添加好友
    @PostMapping("/add")
    public Result<?> addFriend(@RequestBody FriendIdDto friendId, HttpSession session) {

        User loginUser = (User) session.getAttribute("user");

        int status = friendService.addFriend(loginUser.getId(), friendId.getFriendId());

        return switch (status) {
            case 1 -> Result.success("添加好友成功");
            case 2 -> Result.fail("用户不存在");
            case 3 -> Result.fail("不能添加自己");
            case 4 -> Result.fail("已经是好友了");
            default -> Result.fail("服务器错误");
        };
    }

    // 删除好友
    @PostMapping("/delete")
    public Result<?> deleteFriend(@RequestBody FriendIdDto friendId, HttpSession session) {

        User loginUser = (User) session.getAttribute("user");

        friendService.deleteFriend(loginUser.getId(), friendId.getFriendId());

        return Result.success("删除好友成功");
    }

    // 好友列表
    @GetMapping("/list")
    public Result<?> list(HttpSession session) {

        User loginUser = (User) session.getAttribute("user");

        return Result.success(friendService.findFriends(loginUser.getId()));
    }
}
