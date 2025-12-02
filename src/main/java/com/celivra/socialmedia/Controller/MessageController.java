package com.celivra.socialmedia.Controller;

import com.celivra.socialmedia.Common.Result;
import com.celivra.socialmedia.Dto.MessageSendDto;
import com.celivra.socialmedia.Entity.User;
import com.celivra.socialmedia.Service.MessageService;
import jakarta.servlet.http.HttpSession;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/message")
public class MessageController {

    @Autowired
    MessageService messageService;

    // 1. 发消息
    @PostMapping("/send")
    public Result<?> send(@RequestBody MessageSendDto dto, HttpSession session) {
        User loginUser = (User) session.getAttribute("user");
        if (loginUser == null) return Result.fail("未登录");

        messageService.send(loginUser.getId(), dto.getReceiverId(), dto.getContent());
        return Result.success("发送成功");
    }

    // 2. 获取与某人的聊天记录
    @GetMapping("/list")
    public Result<?> list(@RequestParam Integer userId, HttpSession session) {
        User loginUser = (User) session.getAttribute("user");
        if (loginUser == null) return Result.fail("未登录");

        return Result.success(messageService.getMessages(loginUser.getId(), userId));
    }

    // 3. 获取对话列表（跟哪些人聊过天）
    @GetMapping("/conversations")
    public Result<?> conversations(HttpSession session) {
        User loginUser = (User) session.getAttribute("user");
        if (loginUser == null) return Result.fail("未登录");

        return Result.success(messageService.getConversations(loginUser.getId()));
    }

    // 4. 标记与某用户的消息为已读
    @PostMapping("/read")
    public Result<?> read(@RequestParam Integer userId, HttpSession session) {
        User loginUser = (User) session.getAttribute("user");
        if (loginUser == null) return Result.fail("未登录");

        messageService.markRead(loginUser.getId(), userId);
        return Result.success("已读");
    }

    // 5. 获取未读消息总数
    @GetMapping("/unreadCount")
    public Result<?> unreadCount(HttpSession session) {
        User loginUser = (User) session.getAttribute("user");
        if (loginUser == null) return Result.fail("未登录");

        return Result.success(messageService.getUnreadCount(loginUser.getId()));
    }
}
