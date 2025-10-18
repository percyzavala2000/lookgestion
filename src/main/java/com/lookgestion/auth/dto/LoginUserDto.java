package com.lookgestion.auth.dto;

import jakarta.validation.constraints.*;

public class LoginUserDto {
  @NotBlank
  @Email
  private String email;
  @NotBlank
  @Size(min = 6, max = 50)
  private String password;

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
}
