package org.example.fileupload.dto;


import org.example.fileupload.entity.FileStatus;

public record FileDto (
        String id,
        String fileName,
        String userName,
        String fileUrl,
        FileStatus status
) {}
