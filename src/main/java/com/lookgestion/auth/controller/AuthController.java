package com.lookgestion.auth.controller;

import org.springframework.web.bind.annotation.*;
import jakarta.validation.Valid;
import com.lookgestion.auth.dto.CreateUserDto;
import com.lookgestion.auth.dto.LoginUserDto;
import com.lookgestion.auth.service.AuthService;
import com.lookgestion.auth.security.CustomUserDetails;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import java.util.Map;

@RestController
@RequestMapping("/api/auth")
public class AuthController {

  private final AuthService authService;

  public AuthController(AuthService authService) {
    this.authService = authService;
  }

  @PostMapping("/register")
  public Map<String, Object> register(@Valid @RequestBody CreateUserDto dto) {
    return authService.create(dto);
  }

  @PostMapping("/login")
  public Map<String, Object> login(@Valid @RequestBody LoginUserDto dto) {
    return authService.login(dto);
  }

  @GetMapping("/check-status")
  public Map<String, Object> checkStatus(@AuthenticationPrincipal CustomUserDetails userDetails) {
    if (userDetails == null)
      throw new RuntimeException("User not authenticated");
    return authService.checkAuthStatus(userDetails.getUser());
  }
}
