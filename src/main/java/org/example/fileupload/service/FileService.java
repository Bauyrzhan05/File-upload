package org.example.fileupload.service;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.example.fileupload.dto.FileDto;
import org.example.fileupload.entity.File;
import org.example.fileupload.entity.FileStatus;
import org.example.fileupload.mapper.FileMapper;
import org.example.fileupload.repository.FileRepository;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import java.time.LocalDateTime;
import java.util.Optional;

@Service
@Slf4j
@RequiredArgsConstructor
public class FileService {

    private final FileRepository fileRepository;
    private final FileMapper fileMapper;
    private final FileAsyncService fileAsyncService;


    public FileDto upload(MultipartFile multipartFile, String idempotencyKey) {

        Optional<File> existing = fileRepository.findByIdempotencyKey(idempotencyKey);

        if (existing.isPresent()) {
            return fileMapper.toDto(existing.get());
        }

        File file = new File();

        file.setIdempotencyKey(idempotencyKey);
        file.setFileName(multipartFile.getOriginalFilename());
        file.setSize(multipartFile.getSize());
        file.setStatus(FileStatus.PENDING);
        file.setCreatedAt(LocalDateTime.now());
        file.setUserName("Bauyrzhan");

        fileRepository.save(file);

        fileAsyncService.process(file, multipartFile);

        return fileMapper.toDto(file);

    }

}
