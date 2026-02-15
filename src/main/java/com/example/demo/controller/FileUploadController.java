package com.example.demo.controller;

import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.multipart.MultipartFile;

import com.example.demo.common.Result;
import com.example.demo.utils.GcsUtil;

import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.beans.factory.annotation.Value;


@RestController
public class FileUploadController {

    private final GcsUtil gcsUtil;

        public FileUploadController(GcsUtil gcsUtil) {
        this.gcsUtil = gcsUtil;
    }

    @Value("${file.upload.path:./uploads}")
    private String uploadPath;

    @PostMapping("/upload")
public Result<String> upload(MultipartFile file) throws Exception {
    if (file == null || file.isEmpty()) {
        return Result.error("文件不能为空");
    }

    String url = gcsUtil.upload(file.getInputStream(),
                                file.getOriginalFilename(),
                                file.getContentType());

    return Result.success(url);
    }
    

}
