package com.education.controller;

import com.education.common.Result;
import com.education.service.FileService;
import com.education.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.util.HashMap;
import java.util.Map;

@RestController
@RequestMapping("/api/files")
public class FileController {

    @Autowired
    private FileService fileService;

    @Autowired
    private UserService userService;

    /**
     * 上传图片
     */
    @PostMapping("/upload/image")
    public Result<Map<String, String>> uploadImage(@RequestParam("file") MultipartFile file) throws IOException {
        String filePath = fileService.uploadImage(file);
        Map<String, String> result = new HashMap<>();
        result.put("url", "/files/" + filePath);
        return Result.success(result);
    }

    /**
     * 上传头像
     */
    @PostMapping("/upload/avatar")
    public Result<Map<String, String>> uploadAvatar(@RequestParam("file") MultipartFile file) throws IOException {
        String filePath = fileService.uploadImage(file);
        String avatarUrl = "/files/" + filePath;

        // 更新用户头像
        String username = getCurrentUsername();
        userService.updateAvatar(username, avatarUrl);

        Map<String, String> result = new HashMap<>();
        result.put("url", avatarUrl);
        return Result.success(result);
    }

    /**
     * 上传视频
     */
    @PostMapping("/upload/video")
    public Result<Map<String, String>> uploadVideo(@RequestParam("file") MultipartFile file) throws IOException {
        String filePath = fileService.uploadVideo(file);
        Map<String, String> result = new HashMap<>();
        result.put("url", "/files/" + filePath);
        return Result.success(result);
    }

    /**
     * 上传文档
     */
    @PostMapping("/upload/document")
    public Result<Map<String, String>> uploadDocument(@RequestParam("file") MultipartFile file) throws IOException {
        String filePath = fileService.uploadDocument(file);
        Map<String, String> result = new HashMap<>();
        result.put("url", "/files/" + filePath);
        return Result.success(result);
    }

    /**
     * 获取当前登录用户名
     */
    private String getCurrentUsername() {
        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
        return authentication.getName();
    }
}
