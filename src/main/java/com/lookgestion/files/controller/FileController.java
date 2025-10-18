package com.lookgestion.files.controller;

import org.springframework.web.bind.annotation.*;
import org.springframework.http.ResponseEntity;
import org.springframework.http.HttpHeaders;
import org.springframework.core.io.PathResource;
import org.springframework.web.multipart.MultipartFile;
import org.springframework.security.access.prepost.PreAuthorize;
import java.nio.file.Path;
import java.io.IOException;

import com.lookgestion.files.service.FileService;
import com.lookgestion.files.entity.FileMetadata;

@RestController
@RequestMapping("/api/files")
public class FileController {

  private final FileService fileService;

  public FileController(FileService fileService) {
    this.fileService = fileService;
  }

  @PreAuthorize("isAuthenticated()")
  @PostMapping("/upload")
  public ResponseEntity<FileMetadata> upload(@RequestParam("file") MultipartFile file) throws IOException {
    FileMetadata meta = fileService.store(file);
    return ResponseEntity.ok(meta);
  }

  @GetMapping("/{filename:.+}")
  public ResponseEntity<PathResource> serve(@PathVariable String filename) {
    Path p = fileService.resolvePath(filename);
    PathResource r = new PathResource(p);
    if (!r.exists())
      return ResponseEntity.notFound().build();
    return ResponseEntity.ok()
        .header(HttpHeaders.CONTENT_DISPOSITION, "inline; filename=\"" + filename + "\"")
        .body(r);
  }
}
