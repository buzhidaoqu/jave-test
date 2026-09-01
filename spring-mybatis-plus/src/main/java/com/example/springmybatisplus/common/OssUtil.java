package com.example.springmybatisplus.common;

import com.aliyun.oss.OSS;
import com.aliyun.oss.OSSClientBuilder;
import com.aliyun.oss.model.PutObjectRequest;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.util.UUID;

/**
 * OssUtil：封装阿里云 OSS 文件上传（对应文档 16. 文件上传.md 第二节）。
 * 与本地上传（FileController）并存，互不干扰。
 */
@Component
public class OssUtil {

    private static final Logger log = LoggerFactory.getLogger(OssUtil.class);

    // 以下字段都从 application.yml 的 aliyun.oss.* 注入（密钥走环境变量，不硬编码）
    @Value("${aliyun.oss.endpoint}")       private String endpoint;        // OSS 地域节点，如 oss-cn-hangzhou.aliyuncs.com
    @Value("${aliyun.oss.access-key-id}")  private String accessKeyId;     // 阿里云 AccessKeyId
    @Value("${aliyun.oss.access-key-secret}") private String accessKeySecret; // AccessKeySecret（敏感，勿提交）
    @Value("${aliyun.oss.bucket}")         private String bucket;          // 存储桶名
    @Value("${aliyun.oss.dir}")            private String dir;             // 桶内目录前缀，如 plj/

    /**
     * upload：把上传的文件转存到阿里云 OSS，返回公网可访问的 URL。
     * 与本地上传区别：文件不落本地磁盘，直接流推到 OSS，多实例/重启都不丢。
     */
    public String upload(MultipartFile file) throws IOException {
        // 1. 取用户原始文件名，提取扩展名（没有则默认 .jpg）
        String original = file.getOriginalFilename();
        String suffix = "";
        if (original != null && original.contains(".")) {
            suffix = original.substring(original.lastIndexOf("."));
        }
        // 2. 生成唯一文件名：UUID + 原扩展名（防重名 + 保留后缀，浏览器能正确识别）
        String name = UUID.randomUUID() + suffix;
        log.info("OSS 上传准备：bucket={}，key={}{}，原始名={}", bucket, dir, name, original);
        // 3. 用密钥创建 OSS 客户端连接
        OSS oss = new OSSClientBuilder().build(endpoint, accessKeyId, accessKeySecret);
        try {
            // 4. 把文件输入流直接推到 OSS（bucket + 目录 + 文件名），不先存本地
            oss.putObject(new PutObjectRequest(bucket, dir + name, file.getInputStream()));
            log.info("OSS 推送完成：{}{}", dir, name);
        } finally {
            // 5. 用完关闭客户端，释放连接（放 finally 确保异常也关）
            oss.shutdown();
        }
        // 6. 拼接公网访问 URL 返回给前端（所有实例/用户都能直接访问）
        return "https://" + bucket + "." + endpoint + "/" + dir + name;
    }
}
