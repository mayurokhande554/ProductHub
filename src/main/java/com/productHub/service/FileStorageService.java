package com.productHub.service;

import org.springframework.web.multipart.MultipartFile;

public interface FileStorageService {

	    String saveFile(MultipartFile file, String folderName);

	    void deleteFile(String fileName, String folderName);
}
