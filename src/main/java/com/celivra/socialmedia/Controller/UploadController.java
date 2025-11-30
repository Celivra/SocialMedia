package com.celivra.socialmedia.Controller;

import com.celivra.socialmedia.Common.Result;
import com.celivra.socialmedia.Entity.User;
import com.celivra.socialmedia.Service.UserProfileService;
import jakarta.servlet.http.HttpSession;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.io.File;

@RestController
@RequestMapping("/api/upload")
public class UploadController {
    @Autowired
    UserProfileService userProfileService;

    @PostMapping("/media")
    public Result<?> upload(@RequestParam("file") MultipartFile file) throws Exception {

        String original = file.getOriginalFilename();
        String ext = original.substring(original.lastIndexOf("."));
        String filename = System.currentTimeMillis() + ext;

        File dest = new File("upload/" + filename);
        file.transferTo(dest);

        return Result.success("/upload/" + filename);
    }
    // 上传用户头像
    @PostMapping("/avatar")
    public Result<?> uploadAvatar(@RequestParam("file") MultipartFile file,
                                  HttpSession session) throws Exception {

        User user = (User) session.getAttribute("user");
        if (user == null) {
            return Result.fail("未登录");
        }

        // 生成文件名
        String original = file.getOriginalFilename();
        String ext = original.substring(original.lastIndexOf("."));
        String filename = "avatar_" + user.getId() + "_" + System.currentTimeMillis() + ext;

        // 保存文件
        File dest = new File("upload/avatar/" + filename);
        dest.getParentFile().mkdirs(); // 头像路径不存在则创建
        file.transferTo(dest);

        // 更新数据库 user_profile.avatar_url
        String url = "/upload/avatar/" + filename;
        userProfileService.updateAvatar(user.getId(), url);

        return Result.success(url);
    }
}