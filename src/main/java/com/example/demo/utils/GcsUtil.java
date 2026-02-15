package com.example.demo.utils;

import com.google.auth.oauth2.ServiceAccountCredentials;
import com.google.cloud.storage.*;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

import java.io.FileInputStream;
import java.io.InputStream;
import java.util.UUID;

@Component
public class GcsUtil {

    private final Storage storage;
    private final String bucket;
    private final String publicBaseUrl;

    public GcsUtil(
            @Value("${gcs.credentialsPath}") String credentialsPath,
            @Value("${gcs.bucket}") String bucket,
            @Value("${gcs.publicBaseUrl:https://storage.googleapis.com}") String publicBaseUrl
    ) throws Exception {
        this.bucket = bucket;
        this.publicBaseUrl = publicBaseUrl;

        try (InputStream in = new FileInputStream(credentialsPath)) {
            this.storage = StorageOptions.newBuilder()
                    .setCredentials(ServiceAccountCredentials.fromStream(in))
                    .build()
                    .getService();
        }
    }

    /**
     * 上传文件到 GCS，返回可访问 URL（注意：bucket 若非公开，需要你设置权限或改为 Signed URL）
     */
    public String upload(InputStream inputStream, String originalFilename, String contentType) throws Exception {
        String suffix = "";
        if (originalFilename != null && originalFilename.lastIndexOf('.') != -1) {
            suffix = originalFilename.substring(originalFilename.lastIndexOf('.'));
        }
        String objectName = UUID.randomUUID() + suffix;

        BlobId blobId = BlobId.of(bucket, objectName);
        BlobInfo blobInfo = BlobInfo.newBuilder(blobId)
                .setContentType(contentType)
                .build();

        storage.createFrom(blobInfo, inputStream);

        // 组装一个直链（前提：对象/桶对外可读；否则打开会 403）
        return publicBaseUrl + "/" + bucket + "/" + objectName;
    }
}
