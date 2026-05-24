package com.project.lease.web.common.service.impl;

import com.project.lease.common.config.minio.MinioProperties;
import com.project.lease.web.common.service.FileService;
import io.minio.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.UUID;

@Service
public class FileServiceImpl implements FileService {

    @Autowired
    private MinioProperties minioProperties;

    @Autowired
    private MinioClient minioClient;

    @Override
    public String upload(MultipartFile file) throws Exception {


            // 判断桶是否存在
            String bucketName = minioProperties.getBucketName();
            boolean bucketExists  = minioClient.bucketExists(BucketExistsArgs.builder().bucket(bucketName).build());
            if(!bucketExists){
                // 创建桶
                minioClient.makeBucket(MakeBucketArgs.builder().bucket(bucketName).build());
                // 设置权限
                minioClient.setBucketPolicy(SetBucketPolicyArgs.builder().bucket(bucketName).config(createBucketPolicyConfig(bucketName)).build());
            }
            // 然后上传
            // 文件名是 uuid.类型。日期是上级目录。
            // 得到后缀名
            String suffixName = file.getOriginalFilename().substring(file.getOriginalFilename().lastIndexOf('.',file.getOriginalFilename().length()));

//            String fileName  = new SimpleDateFormat("yyyyMMdd").format(new Date()) + "/" + UUID.randomUUID() + suffixName;
            String fileName  = new SimpleDateFormat("yyyyMMdd").format(new Date()) + "/"
                    + UUID.randomUUID().toString().replace("-","")
                    + suffixName;
            // 然后上传到桶中
            // 原先使用的是 minioClient.uploadObject() 但只能从磁盘中上传。显然图片不在磁盘中。
            // 所以可以使用 minioClient.putObject()
            minioClient.putObject(PutObjectArgs.builder()
                    .bucket(bucketName)
                    .object(fileName)
                    .stream(file.getInputStream(),file.getSize(),-1)
                    .contentType("image/png")
                    .build());

            // 返回地址
            // String url = minioProperties.getEndpoint() + "/" + bucketName+"/"+fileName;
            // 当然可以使用String.join方法
           return String.join("/",minioProperties.getEndpoint(),bucketName,fileName);

    }
    private String createBucketPolicyConfig(String bucketName){
        // 允许所有人读
        return """
           {
              "Statement" : [ {
                "Action" : "s3:GetObject",
                "Effect" : "Allow",
                "Principal" : "*",
                "Resource" : "arn:aws:s3:::%s/*"
              } ],
              "Version" : "2012-10-17"
           }
           """.formatted(bucketName);
    }
}
