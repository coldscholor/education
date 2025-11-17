package com.education.util;

import com.education.exception.BusinessException;
import org.springframework.web.multipart.MultipartFile;

import java.io.File;
import java.io.IOException;
import java.util.Arrays;
import java.util.List;
import java.util.UUID;

public class FileUtil {

    private static final List<String> IMAGE_EXTENSIONS = Arrays.asList("jpg", "jpeg", "png", "gif");
    private static final List<String> VIDEO_EXTENSIONS = Arrays.asList("mp4", "avi", "mov");
    private static final long IMAGE_MAX_SIZE = 5 * 1024 * 1024; // 5MB
    private static final long VIDEO_MAX_SIZE = 500 * 1024 * 1024; // 500MB

    /**
     * 验证图片文件
     */
    public static void validateImageFile(MultipartFile file) {
        if (file.isEmpty()) {
            throw new BusinessException("文件不能为空");
        }

        String originalFilename = file.getOriginalFilename();
        if (originalFilename == null) {
            throw new BusinessException("文件名不能为空");
        }

        String extension = getFileExtension(originalFilename);
        if (!IMAGE_EXTENSIONS.contains(extension.toLowerCase())) {
            throw new BusinessException("只支持JPG、PNG、GIF格式的图片");
        }

        if (file.getSize() > IMAGE_MAX_SIZE) {
            throw new BusinessException("图片大小不能超过5MB");
        }
    }

    /**
     * 验证视频文件
     */
    public static void validateVideoFile(MultipartFile file) {
        if (file.isEmpty()) {
            throw new BusinessException("文件不能为空");
        }

        String originalFilename = file.getOriginalFilename();
        if (originalFilename == null) {
            throw new BusinessException("文件名不能为空");
        }

        String extension = getFileExtension(originalFilename);
        if (!VIDEO_EXTENSIONS.contains(extension.toLowerCase())) {
            throw new BusinessException("只支持MP4、AVI、MOV格式的视频");
        }

        if (file.getSize() > VIDEO_MAX_SIZE) {
            throw new BusinessException("视频大小不能超过500MB");
        }
    }

    /**
     * 生成随机文件名
     */
    public static String generateFileName(String originalFilename) {
        String extension = getFileExtension(originalFilename);
        return UUID.randomUUID().toString().replace("-", "") + "." + extension;
    }

    /**
     * 获取文件扩展名
     */
    public static String getFileExtension(String filename) {
        int lastDotIndex = filename.lastIndexOf(".");
        if (lastDotIndex == -1) {
            return "";
        }
        return filename.substring(lastDotIndex + 1);
    }

    /**
     * 保存文件
     */
    public static String saveFile(MultipartFile file, String uploadPath, String subDir) throws IOException {
        String fileName = generateFileName(file.getOriginalFilename());
        String dirPath = uploadPath + subDir;

        File dir = new File(dirPath);
        if (!dir.exists()) {
            dir.mkdirs();
        }

        String filePath = dirPath + File.separator + fileName;
        file.transferTo(new File(filePath));

        return subDir + "/" + fileName;
    }
}
