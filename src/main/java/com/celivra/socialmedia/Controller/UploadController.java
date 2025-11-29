package com.celivra.socialmedia.Controller;

import com.celivra.socialmedia.Common.Result;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.io.File;

@RestController
@RequestMapping("/api/upload")
public class UploadController {

    @GetMapping("/media")
    public Result<?> upload(@RequestParam("file") MultipartFile file) throws Exception {

        String original = file.getOriginalFilename();
        String ext = original.substring(original.lastIndexOf("."));
        String filename = System.currentTimeMillis() + ext;

        File dest = new File("upload/" + filename);
        file.transferTo(dest);

        return Result.success("/upload/" + filename);
    }
}