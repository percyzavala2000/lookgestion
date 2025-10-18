package com.lookgestion.auth.service;

import org.springframework.stereotype.Service;
import org.springframework.security.crypto.password.PasswordEncoder;
import com.lookgestion.auth.dto.CreateUserDto;
import com.lookgestion.auth.dto.LoginUserDto;
import com.lookgestion.auth.entity.User;
import com.lookgestion.auth.repository.UserRepository;
import com.lookgestion.auth.security.JwtTokenProvider;
import java.util.*;

@Service
public class AuthService {

  private final UserRepository userRepository;
  private final PasswordEncoder passwordEncoder;
  private final JwtTokenProvider tokenProvider;

  public AuthService(UserRepository userRepository, PasswordEncoder passwordEncoder, JwtTokenProvider tokenProvider) {
    this.userRepository = userRepository;
    this.passwordEncoder = passwordEncoder;
    this.tokenProvider = tokenProvider;
  }

  public Map<String, Object> create(CreateUserDto dto) {
    if (userRepository.findByEmail(dto.getEmail()).isPresent())
      throw new RuntimeException("Email already in use");
    User user = new User();
    user.setEmail(dto.getEmail());
    user.setFullName(dto.getFullName());
    user.setPassword(passwordEncoder.encode(dto.getPassword()));
    user.setRoles(List.of("user"));
    userRepository.save(user);
    Map<String, Object> res = new HashMap<>();
    res.put("id", user.getId());
    res.put("email", user.getEmail());
    res.put("fullName", user.getFullName());
    res.put("token", generateToken(user));
    return res;
  }

  public Map<String, Object> login(LoginUserDto dto) {
    User user = userRepository.findByEmail(dto.getEmail())
        .orElseThrow(() -> new RuntimeException("Credentials are not valid (email)"));
    if (!passwordEncoder.matches(dto.getPassword(), user.getPassword()))
      throw new RuntimeException("Credentials are not valid (password)");
    Map<String, Object> res = new HashMap<>();
    res.put("id", user.getId());
    res.put("email", user.getEmail());
    res.put("fullName", user.getFullName());
    res.put("token", generateToken(user));
    return res;
  }

  public Map<String, Object> checkAuthStatus(User user) {
    Map<String, Object> res = new HashMap<>();
    res.put("id", user.getId());
    res.put("email", user.getEmail());
    res.put("fullName", user.getFullName());
    res.put("token", generateToken(user));
    return res;
  }

  private String generateToken(User user) {
    Map<String, Object> claims = new HashMap<>();
    claims.put("sub", user.getEmail());
    claims.put("id", user.getId().toString());
    claims.put("roles", user.getRoles());
    return tokenProvider.createToken(claims);
  }
}
