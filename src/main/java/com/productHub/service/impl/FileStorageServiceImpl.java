package com.productHub.service.impl;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.nio.file.StandardCopyOption;
import java.util.UUID;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import com.productHub.exception.FileStorageException;
import com.productHub.service.FileStorageService;


@Service
public class FileStorageServiceImpl implements FileStorageService {

	@Value("${file.upload-dir}")
	private String uploadDir;

	@Override
	public String saveFile(MultipartFile file, String folderName) {
		if (file == null || file.isEmpty()) {
			throw new FileStorageException("Please select a file. ");
		}

		String originalFileName = file.getOriginalFilename();

		if (originalFileName == null || originalFileName.isBlank()) {
			throw new FileStorageException("Invalid File Name");
		}

		String extension = getFileExtension(originalFileName);

		if (!isValidImage(extension)) {
			throw new FileStorageException("Only JPG, JPEG, PNG and WEBP images are allowed.");
		}

		String uniqueFileName = UUID.randomUUID() + "." + extension;

		try {
			Path uploadPath = Paths.get(uploadDir, folderName);

			if (!Files.exists(uploadPath)) {
				Files.createDirectories(uploadPath);
			}

			Path filePath = uploadPath.resolve(uniqueFileName);

			Files.copy(file.getInputStream(), filePath, StandardCopyOption.REPLACE_EXISTING);

			return uniqueFileName;
		} catch (IOException e) {
			throw new FileStorageException("Unable to store file", e);
		}
	}

	@Override
	public void deleteFile(String fileName, String folderName) {

		try {
			Path filePath = Paths.get(uploadDir, folderName, fileName);
			Files.deleteIfExists(filePath);
		} catch (IOException e) {
			throw new FileStorageException("Unable to delete file", e);
		}
	}
	
	private String getFileExtension(String fileName) {
		int index = fileName.lastIndexOf(".");
		
		if (index == -1) {
			return "";
		}
		
		return fileName.substring(index+1).toLowerCase();
	}
	
	private boolean isValidImage(String extension) {
		return extension.equals("jpg")
				|| extension.equals("jpeg")
				|| extension.equals("png")
				|| extension.equals("webp");
	}

}
