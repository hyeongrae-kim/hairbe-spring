package com.example.hairbackend.infrastructure.storage;

import com.amazonaws.HttpMethod;
import com.amazonaws.services.s3.AmazonS3;
import com.amazonaws.services.s3.model.*;
import com.amazonaws.util.IOUtils;
import com.example.hairbackend.domain.common.exception.FileNotFoundException;
import com.example.hairbackend.domain.common.service.FileServerService;
import com.example.hairbackend.common.CustomMultipartFile;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.net.URL;
import java.net.URLDecoder;
import java.util.Date;

@Slf4j
@Service
@RequiredArgsConstructor
public class AwsS3FileServerServiceImpl implements FileServerService {
    private final AmazonS3 amazonS3;
    public static final long URL_EXPIRATION_TIME = 1800000;
    public static final long URL_EXPIRATION_UPLOAD_TIME = 360000;

    @Value("${cloud.aws.s3.env.path}")
    private String facePath;

    @Override
    public String uploadFile(String bucket, MultipartFile multipartFile, String s3FileName) throws IOException {
        ObjectMetadata objMeta = new ObjectMetadata();
        objMeta.setContentLength(multipartFile.getInputStream().available());
        amazonS3.putObject(bucket, facePath +s3FileName, multipartFile.getInputStream(), objMeta);
        return URLDecoder.decode(amazonS3.getUrl(bucket, s3FileName).toString(), "utf-8");
    }

    @Override
    public String uploadPresignedUrl(String bucket, String name){
        Date expiration = new Date(System.currentTimeMillis() + URL_EXPIRATION_UPLOAD_TIME);
        GeneratePresignedUrlRequest generatePresignedUrlRequest = new GeneratePresignedUrlRequest(bucket, name)
                .withMethod(HttpMethod.PUT)
                .withExpiration(expiration);
        URL url = amazonS3.generatePresignedUrl(generatePresignedUrlRequest);
        return url.toString();
    }

    @Override
    public String getPresignedUrl(String bucket, String path, String name) {
        return getPresignedUrl(bucket, path + name);
    }

    @Override
    public String getPresignedUrl(String bucket, String pathName) {
        fileExists(bucket, pathName);
        Date expiration = new Date(System.currentTimeMillis() + URL_EXPIRATION_TIME);
        GeneratePresignedUrlRequest generatePresignedUrlRequest = new GeneratePresignedUrlRequest(bucket, pathName)
                .withMethod(HttpMethod.GET)
                .withExpiration(expiration);

        URL url = amazonS3.generatePresignedUrl(generatePresignedUrlRequest);
        return url.toString();
    }

    @Override
    public MultipartFile downloadFile(String bucket, String serverFileName) throws IOException {
        S3Object s3Object = amazonS3.getObject(new GetObjectRequest(bucket, serverFileName));
        S3ObjectInputStream objectInputStream = s3Object.getObjectContent();
        byte[] bytes = IOUtils.toByteArray(objectInputStream);
        File tempFile = File.createTempFile("temp", ".jpg");
        try (FileOutputStream fos = new FileOutputStream(tempFile)) {
            fos.write(bytes);
        }
        MultipartFile multipartFile = new CustomMultipartFile(tempFile, serverFileName, "image/jpeg");
        return multipartFile;
    }

    @Override
    public boolean fileExists(String bucket, String path, String s3FileName) {
        return fileExists(bucket, path + s3FileName);
    }

    @Override
    public boolean fileExists(String bucket, String path) {
        if (!amazonS3.doesObjectExist(bucket, path)){
            throw new FileNotFoundException("존재하지 않는 파일입니다.");
        }
        return true;
    }

    @Override
    public boolean isFileExists(String bucket, String path) {
        if (!amazonS3.doesObjectExist(bucket, path)){
            return false;
        }
        return true;
    }
}