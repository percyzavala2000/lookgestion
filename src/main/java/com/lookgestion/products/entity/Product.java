package com.lookgestion.products.entity;

import jakarta.persistence.*;
import java.util.*;
import com.lookgestion.auth.entity.User;

@Entity(name = "products")
public class Product {

  @Id
  @GeneratedValue
  private java.util.UUID id;

  @Column(unique = true, nullable = false, columnDefinition = "text")
  private String title;

  private Double price = 0.0;

  @Column(columnDefinition = "text")
  private String description;

  @Column(unique = true, nullable = false, columnDefinition = "text")
  private String slug;

  private Integer stock = 0;

  @ElementCollection
  @CollectionTable(name = "product_sizes", joinColumns = @JoinColumn(name = "product_id"))
  @Column(name = "size")
  private List<String> sizes = new ArrayList<>();

  private String gender;

  @ElementCollection
  @CollectionTable(name = "product_tags", joinColumns = @JoinColumn(name = "product_id"))
  @Column(name = "tag")
  private List<String> tags = new ArrayList<>();

  @ElementCollection
  @CollectionTable(name = "product_images", joinColumns = @JoinColumn(name = "product_id"))
  @Column(name = "image_url")
  private List<String> images = new ArrayList<>();

  @ManyToOne(fetch = FetchType.EAGER)
  @JoinColumn(name = "user_id")
  private User user;

  @PrePersist
  public void prePersist() {
    if (this.slug == null || this.slug.isBlank()) {
      this.slug = this.title;
    }
    this.slug = formatSlug(this.slug);
  }

  @PreUpdate
  public void preUpdate() {
    if (this.slug == null || this.slug.isBlank()) {
      this.slug = this.title;
    }
    this.slug = formatSlug(this.slug);
  }

  private String formatSlug(String s) {
    return s.toLowerCase().replace(' ', '_').replace("'", "");
  }

  public java.util.UUID getId() {
    return id;
  }

  public void setId(java.util.UUID id) {
    this.id = id;
  }

  public String getTitle() {
    return title;
  }

  public void setTitle(String title) {
    this.title = title;
  }

  public Double getPrice() {
    return price;
  }

  public void setPrice(Double price) {
    this.price = price;
  }

  public String getDescription() {
    return description;
  }

  public void setDescription(String description) {
    this.description = description;
  }

  public String getSlug() {
    return slug;
  }

  public void setSlug(String slug) {
    this.slug = slug;
  }

  public Integer getStock() {
    return stock;
  }

  public void setStock(Integer stock) {
    this.stock = stock;
  }

  public List<String> getSizes() {
    return sizes;
  }

  public void setSizes(List<String> sizes) {
    this.sizes = sizes;
  }

  public String getGender() {
    return gender;
  }

  public void setGender(String gender) {
    this.gender = gender;
  }

  public List<String> getTags() {
    return tags;
  }

  public void setTags(List<String> tags) {
    this.tags = tags;
  }

  public List<String> getImages() {
    return images;
  }

  public void setImages(List<String> images) {
    this.images = images;
  }

  public User getUser() {
    return user;
  }

  public void setUser(User user) {
    this.user = user;
  }
}
