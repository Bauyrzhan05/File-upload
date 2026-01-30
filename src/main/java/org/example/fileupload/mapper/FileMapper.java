package org.example.fileupload.mapper;

import org.example.fileupload.dto.FileDto;
import org.example.fileupload.entity.File;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface FileMapper {

    public File toEntity(FileDto fileDto);
    public FileDto toDto(File file);
}
