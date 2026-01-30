package org.example.fileupload.entity;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.index.Indexed;
import org.springframework.data.mongodb.core.mapping.Document;

import java.time.LocalDateTime;

@Document(collection = "files")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class File {

    @Id
    private String id;

    @Indexed(unique = true)
    private String idempotencyKey;

    private String userName;
    private String fileName;
    private String fileUrl;
    private Long size;
    private FileStatus status;
    private LocalDateTime createdAt;

}
















