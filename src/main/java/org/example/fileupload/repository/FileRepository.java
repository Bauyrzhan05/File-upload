package org.example.fileupload.repository;

import org.example.fileupload.entity.File;
import org.springframework.data.mongodb.repository.MongoRepository;

import java.util.Optional;

public interface FileRepository extends MongoRepository<File, String> {

    Optional<File> findByIdempotencyKey(String idempotencyKey);
}
