package com.example.springmybatisplus.controller;

import com.example.springmybatisplus.common.OssUtil;
import com.example.springmybatisplus.common.ResultCode;
import com.example.springmybatisplus.common.Results;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.util.HashMap;
import java.util.Map;

/**
 * OSS 文件上传接口（生产推荐，对应文档 16. 文件上传.md 第二节）。
 * 路径 /api/oss/upload，与本地上传 FileController（/api/file/upload）并存，互不影响。
 */
@Tag(name = "文件上传-OSS", description = "阿里云 OSS 上传，生产推荐")
@RestController
@RequestMapping("/api/oss")
public class OssController {

    private static final Logger log = LoggerFactory.getLogger(OssController.class);

    private final OssUtil ossUtil;

    // 构造注入（Spring 推荐，替代 @Autowired 字段注入）
    public OssController(OssUtil ossUtil) {
        this.ossUtil = ossUtil;
    }

    /**
     * upload：接收前端文件，上传到阿里云 OSS，返回公网可访问 URL。
     * 入参名 "file" 要和前端 FormData 的 key 对应（与本地上传一致）。
     */
    @Operation(summary = "OSS 上传文件", description = "MultipartFile 形式上传到阿里云 OSS，返回 https://bucket.oss... 公网 URL")
    @PostMapping("/upload")
    public Object upload(@RequestParam("file") MultipartFile file) {
        // 1. 空文件校验
        if (file.isEmpty()) {
            log.warn("OSS 上传失败：文件为空");
            return Results.fail(ResultCode.PARAM_ERROR, "文件不能为空");
        }
        log.info("OSS 上传开始：原始文件名={}，大小={} bytes", file.getOriginalFilename(), file.getSize());
        try {
            // 2. 调用 OssUtil 上传，拿到公网 URL
            String url = ossUtil.upload(file);
            log.info("OSS 上传成功：返回 URL={}", url);
            // 3. 返回 URL 给前端
            Map<String, String> data = new HashMap<>();
            data.put("url", url);
            return Results.success(data);
        } catch (IOException e) {
            // 4. 上传失败（网络/密钥/桶不存在等）→ 捕获返回友好提示
            log.error("OSS 上传失败：{}", e.getMessage(), e);
            return Results.fail(ResultCode.ERROR, "OSS 上传失败：" + e.getMessage());
        }
    }
}
