package com.lookgestion.common.dto;

import java.time.Instant;

public class ApiResponse<T> {
  private boolean ok;
  private T data;
  private String message;
  private Instant timestamp = Instant.now();

  public ApiResponse(boolean ok, T data, String message) {
    this.ok = ok;
    this.data = data;
    this.message = message;
  }

  public boolean isOk() {
    return ok;
  }

  public void setOk(boolean ok) {
    this.ok = ok;
  }

  public T getData() {
    return data;
  }

  public void setData(T data) {
    this.data = data;
  }

  public String getMessage() {
    return message;
  }

  public void setMessage(String message) {
    this.message = message;
  }

  public Instant getTimestamp() {
    return timestamp;
  }

  public void setTimestamp(Instant timestamp) {
    this.timestamp = timestamp;
  }
}
