package com.lookgestion.auth.entity;

import jakarta.persistence.*;
import java.util.*;

@Entity(name = "users")
public class User {

  @Id
  @GeneratedValue
  private java.util.UUID id;

  @Column(unique = true, nullable = false)
  private String email;

  @Column(columnDefinition = "text")
  private String password;

  @Column(columnDefinition = "text")
  private String fullName;

  private Boolean isActive = true;

  @ElementCollection(fetch = FetchType.EAGER)
  @CollectionTable(name = "user_roles", joinColumns = @JoinColumn(name = "user_id"))
  @Column(name = "role")
  private List<String> roles = new ArrayList<>();

  public java.util.UUID getId() {
    return id;
  }

  public void setId(java.util.UUID id) {
    this.id = id;
  }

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

  public Boolean getIsActive() {
    return isActive;
  }

  public void setIsActive(Boolean a) {
    this.isActive = a;
  }

  public List<String> getRoles() {
    return roles;
  }

  public void setRoles(List<String> r) {
    this.roles = r;
  }
}
