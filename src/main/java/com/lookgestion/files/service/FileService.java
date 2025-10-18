package com.lookgestion.files.service;

import org.springframework.stereotype.Service;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.util.StringUtils;
import org.springframework.web.multipart.MultipartFile;
import java.io.IOException;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.nio.file.Files;

import com.lookgestion.files.entity.FileMetadata;
import com.lookgestion.files.repository.FileMetadataRepository;

@Service
public class FileService {

  @Value("${file.upload-dir:uploads}")
  private String uploadDir;

  private final FileMetadataRepository metadataRepository;

  public FileService(FileMetadataRepository metadataRepository) {
    this.metadataRepository = metadataRepository;
  }

  public FileMetadata store(MultipartFile file) throws IOException {
    String original = StringUtils.cleanPath(file.getOriginalFilename());
    String filename = System.currentTimeMillis() + "_" + original;
    Path dir = Paths.get(uploadDir);
    Files.createDirectories(dir);
    Path target = dir.resolve(filename);
    Files.copy(file.getInputStream(), target);
    FileMetadata meta = new FileMetadata();
    meta.setFilename(filename);
    meta.setSize(file.getSize());
    meta.setContentType(file.getContentType());
    metadataRepository.save(meta);
    return meta;
  }

  public Path resolvePath(String filename) {
    return Paths.get(uploadDir).resolve(filename);
  }
}
