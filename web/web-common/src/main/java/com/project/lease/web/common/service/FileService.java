package com.project.lease.web.common.service;

import org.springframework.web.multipart.MultipartFile;

public interface FileService {
    String upload(MultipartFile file) throws Exception;
}
