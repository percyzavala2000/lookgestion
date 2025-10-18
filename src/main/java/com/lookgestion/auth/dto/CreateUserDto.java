package com.lookgestion.auth.dto;

import jakarta.validation.constraints.*;

public class CreateUserDto {

  @NotBlank
  @Email
  private String email;

  @NotBlank
  @Size(min = 6, max = 50)
  private String password;

  @NotBlank
  private String fullName;

  public String getEmail() {
    return email;
  }

  public void setEmail(String e) {
    this.email = e;
  }

  public String getPassword() {
    return password;
  }

  public void setPassword(String p) {
    this.password = p;
  }

  public String getFullName() {
    return fullName;
  }

  public void setFullName(String f) {
    this.fullName = f;
  }
}
