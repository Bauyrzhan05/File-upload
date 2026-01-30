package org.example.fileupload.service;

import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.UUID;

@Service
public class StorageService {

    private static final String UPLOAD_DIR = "uploads/";

    public String upload(MultipartFile file) throws IOException {
        Files.createDirectories(Path.of(UPLOAD_DIR));

        String fileName = UUID.randomUUID() + "_" + file.getOriginalFilename();
        Path path = Path.of(UPLOAD_DIR + fileName);

        Files.copy(file.getInputStream(), path);

        return path.toString();
    }
}
