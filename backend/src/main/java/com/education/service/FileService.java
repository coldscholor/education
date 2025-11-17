package com.education.service;

import com.education.util.FileUtil;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;

@Service
public class FileService {

    @Value("${file.upload-path}")
    private String uploadPath;

    /**
     * 上传图片
     */
    public String uploadImage(MultipartFile file) throws IOException {
        FileUtil.validateImageFile(file);
        return FileUtil.saveFile(file, uploadPath, "images");
    }

    /**
     * 上传视频
     */
    public String uploadVideo(MultipartFile file) throws IOException {
        FileUtil.validateVideoFile(file);
        return FileUtil.saveFile(file, uploadPath, "videos");
    }

    /**
     * 上传文档
     */
    public String uploadDocument(MultipartFile file) throws IOException {
        return FileUtil.saveFile(file, uploadPath, "documents");
    }
}
