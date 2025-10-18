package com.lookgestion.products.dto;

import jakarta.validation.constraints.*;
import java.util.List;

public class CreateProductDto {
  @NotBlank
  private String title;
  @Positive
  @Null
  private Double price;
  private String description;
  private String slug;
  @Positive
  @Null
  private Integer stock;
  @NotNull
  private List<@NotBlank String> sizes;
  @NotBlank
  @Pattern(regexp = "men|women|kid|unisex")
  private String gender;
  private List<@NotBlank String> tags;
  private List<@NotBlank String> images;

  public String getTitle() {
    return title;
  }

  public void setTitle(String t) {
    this.title = t;
  }

  public Double getPrice() {
    return price;
  }

  public void setPrice(Double p) {
    this.price = p;
  }

  public String getDescription() {
    return description;
  }

  public void setDescription(String d) {
    this.description = d;
  }

  public String getSlug() {
    return slug;
  }

  public void setSlug(String s) {
    this.slug = s;
  }

  public Integer getStock() {
    return stock;
  }

  public void setStock(Integer s) {
    this.stock = s;
  }

  public java.util.List<String> getSizes() {
    return sizes;
  }

  public void setSizes(java.util.List<String> s) {
    this.sizes = s;
  }

  public String getGender() {
    return gender;
  }

  public void setGender(String g) {
    this.gender = g;
  }

  public java.util.List<String> getTags() {
    return tags;
  }

  public void setTags(java.util.List<String> t) {
    this.tags = t;
  }

  public java.util.List<String> getImages() {
    return images;
  }

  public void setImages(java.util.List<String> i) {
    this.images = i;
  }
}
