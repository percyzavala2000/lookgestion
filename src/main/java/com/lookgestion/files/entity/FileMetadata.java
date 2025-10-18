package com.lookgestion.files.entity;

import jakarta.persistence.*;
import java.time.Instant;
import java.util.UUID;

@Entity(name = "file_metadata")
public class FileMetadata {

  @Id
  @GeneratedValue
  private UUID id;
  @Column(nullable = false)
  private String filename;
  private Long size;
  private String contentType;
  private Instant uploadedAt = Instant.now();

  public UUID getId() {
    return id;
  }

  public void setId(UUID id) {
    this.id = id;
  }

  public String getFilename() {
    return filename;
  }

  public void setFilename(String f) {
    this.filename = f;
  }

  public Long getSize() {
    return size;
  }

  public void setSize(Long s) {
    this.size = s;
  }

  public String getContentType() {
    return contentType;
  }

  public void setContentType(String c) {
    this.contentType = c;
  }

  public Instant getUploadedAt() {
    return uploadedAt;
  }

  public void setUploadedAt(Instant a) {
    this.uploadedAt = a;
  }
}
