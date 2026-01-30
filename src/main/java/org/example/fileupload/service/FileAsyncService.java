package org.example.fileupload.service;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.example.fileupload.entity.File;
import org.example.fileupload.entity.FileStatus;
import org.example.fileupload.repository.FileRepository;
import org.springframework.scheduling.annotation.Async;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

@Service
@RequiredArgsConstructor
@Slf4j
public class FileAsyncService {

    private final StorageService storageService;
    private final FileRepository fileRepository;

    @Async
    public void process(File file, MultipartFile multipartFile) {

        try {
            String path = storageService.upload(multipartFile);

            file.setFileUrl(path);
            file.setStatus(FileStatus.UPLOADED);
            fileRepository.save(file);

        } catch (Exception e) {
            log.error("File upload failed", e);

            file.setStatus(FileStatus.FAILED);
            fileRepository.save(file);
        }
    }
}
