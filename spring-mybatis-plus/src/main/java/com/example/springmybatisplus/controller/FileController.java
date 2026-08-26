package com.example.springmybatisplus.controller;

import com.example.springmybatisplus.common.ResultCode;
import com.example.springmybatisplus.common.Results;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.multipart.MultipartFile;

import java.io.File;
import java.io.IOException;
import java.util.HashMap;
import java.util.Map;

/**
 * 文件上传（本地存储版，学习用）。
 * 对应文档 16. 文件上传.md 第一节。
 * 生产环境应改用阿里云 OSS（见文档第二节）。
 */
@Tag(name = "文件上传-本地", description = "本地上传，存 /tmp/uploads，学习用")
@RestController
@RequestMapping("/api/file")
public class FileController {

    // 本地保存目录（学习用，生产用 OSS）。结尾带 "/"，拼文件名时直接字符串相加
    private final String UPLOAD_DIR = "/tmp/uploads/";

    /**
     * upload：接收前端上传的文件，存到本地，返回可访问的 URL。
     * 路径 POST /api/file/upload，入参名 "file" 要和前端 FormData 的 key 对应。
     */
    @Operation(summary = "本地上传文件", description = "MultipartFile 形式上传，返回 /files/xxx 本地访问 URL")
    @PostMapping("/upload")
    public Results<Map<String, String>> upload(@RequestParam("file") MultipartFile file) {
        // 1. 空文件校验：没选文件就提交，file 为空 → 直接报错返回
        if (file.isEmpty()) {
            return Results.fail(ResultCode.PARAM_ERROR, "文件不能为空");
        }
        // 2. 取用户原始文件名（用户可控、不可信，可能含 / \ 或 ../ 路径穿越字符，可能为空）
        String original = file.getOriginalFilename();
        if (original == null) {
            original = "unknown";
        }
        // 3. 生成安全文件名：
        //    - 前缀 System.currentTimeMillis() 保证不重名（避免互相覆盖）
        //    - replaceAll("[\\\\/]", "_") 把 \ 和 / 换成 _，防止路径穿越攻击
        String safeName = System.currentTimeMillis() + "_" + original.replaceAll("[\\\\/]", "_");
        // 4. 拼出目标文件对象（注意：这里只是"描述一个文件路径"，还没真正写盘）
        File dest = new File(UPLOAD_DIR + safeName);
        try {
            // 确保父目录存在（首次上传 /tmp/uploads 可能不存在）
            File parent = dest.getParentFile();
            if (parent != null && !parent.exists()) {
                parent.mkdirs();
            }
            // 5. transferTo：把上传的临时文件内容真正写到 dest 路径（落盘）
            file.transferTo(dest);
        } catch (IOException e) {
            // 6. 写盘失败（磁盘满/权限不足等）→ 捕获异常返回友好提示
            return Results.fail(ResultCode.ERROR, "上传失败：" + e.getMessage());
        }
        // 7. 返回"可通过 HTTP 访问的 URL"（不是服务器本地绝对路径），需配静态资源映射
        Map<String, String> data = new HashMap<>();
        data.put("url", "/files/" + safeName);
        return Results.success(data);
    }
}
