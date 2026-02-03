package com.demo.app.service;

import com.demo.app.exception.AppException;
import com.demo.app.exception.ErrorCode;
import com.demo.app.type.DirNameEnum;
import jakarta.annotation.PostConstruct;
import lombok.RequiredArgsConstructor;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;
import org.springframework.util.StringUtils;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.nio.file.StandardCopyOption;
import java.util.List;
import java.util.Objects;

@Service
@RequiredArgsConstructor
public class FileStorageService {

    private static final Logger log = LoggerFactory.getLogger(FileStorageService.class);
    private Path fileStorageLocation;

    @PostConstruct
    public void init() {
        this.fileStorageLocation = Paths.get("./opt/upload").toAbsolutePath().normalize();
        log.info(fileStorageLocation.toString());
        try {
            Files.createDirectories(this.fileStorageLocation);
        } catch (IOException ex) {
            throw new AppException(ErrorCode.FILE_EMPTY, ex.getMessage());
        }
    }

    public String storeFileById(String id, MultipartFile file, DirNameEnum subDirectory) {
        String fileName = StringUtils.cleanPath(Objects.requireNonNull(file.getOriginalFilename()));
        try {
            if (fileName.contains("..")) {
                throw new AppException(ErrorCode.FILE_EMPTY);
            }

            String newFileName = id + fileName.substring(fileName.lastIndexOf("."));

            Path targetLocation = this.fileStorageLocation.resolve(subDirectory.getValue());
            Files.createDirectories(targetLocation);
            log.info(targetLocation.toString());

            Path filePath = targetLocation.resolve(newFileName);
            Files.copy(file.getInputStream(), filePath, StandardCopyOption.REPLACE_EXISTING);

            return '/' + subDirectory.getValue() + '/' + newFileName;

        } catch (IOException ex) {
            throw new AppException(ErrorCode.FILE_EMPTY, ex.getMessage());
        }
    }

    public void deleteFileByPath(String path) {
        try {
            Path url = this.fileStorageLocation.resolve(path.substring(1));
            Files.delete(url);
        } catch (IOException ex) {
            throw new AppException(ErrorCode.FILE_EMPTY, ex.getMessage());
        }
    }

    public String storeFileByIdCommon(String id, MultipartFile file, DirNameEnum subDirectory) {
        String fileName = StringUtils.cleanPath(Objects.requireNonNull(file.getOriginalFilename()));

        try {
            if (fileName.contains("..")) {
                throw new AppException(ErrorCode.FILE_EMPTY);
            }

            // Trích xuất phần tên không có đuôi và phần đuôi
            int lastDotIndex = fileName.lastIndexOf(".");
            String fileNameWithoutExtension = "";
            String extension = "";

            if (lastDotIndex > 0) {
                fileNameWithoutExtension = fileName.substring(0, lastDotIndex);
                extension = fileName.substring(lastDotIndex);
            } else {
                fileNameWithoutExtension = fileName;
            }

            String newFileName = id + "_" + fileNameWithoutExtension + extension;

            Path targetLocation = this.fileStorageLocation.resolve(subDirectory.getValue());
            Files.createDirectories(targetLocation);
            log.info(targetLocation.toString());

            Path filePath = targetLocation.resolve(newFileName);
            Files.copy(file.getInputStream(), filePath, StandardCopyOption.REPLACE_EXISTING);

            return newFileName;
        } catch (IOException ex) {
            throw new AppException(ErrorCode.FILE_EMPTY, ex.getMessage());
        }
    }

    public String storeChildFilesByName(String id, List<String> childId, List<MultipartFile> files, DirNameEnum subDirectory) throws Exception {
        StringBuilder filePaths = new StringBuilder();
        int fileCount = Math.min(childId.size(), files.size());

        try {
            for (int i = 0; i < fileCount; i++) {
                MultipartFile file = files.get(i);
                String fileName = StringUtils.cleanPath(Objects.requireNonNull(file.getOriginalFilename()));

                if (fileName.contains("..")) {
                    throw new AppException(ErrorCode.FILE_EMPTY);
                }


                String newFileName = id + "-" + childId.get(i) + fileName.substring(fileName.lastIndexOf("."));

                Path targetLocation = this.fileStorageLocation.resolve(subDirectory.getValue());
                Files.createDirectories(targetLocation);

                Path filePath = targetLocation.resolve(newFileName);
                Files.copy(file.getInputStream(), filePath, StandardCopyOption.REPLACE_EXISTING);

                filePaths.append("/").append(subDirectory.getValue()).append("/").append(newFileName).append("\n");
            }

            return filePaths.toString().trim();

        } catch (IOException ex) {
            throw new AppException(ErrorCode.FILE_EMPTY, ex.getMessage());
        }
    }
}