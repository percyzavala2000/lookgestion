package com.lookgestion.products.service;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import java.util.*;
import java.util.stream.Collectors;
import com.lookgestion.products.dto.CreateProductDto;
import com.lookgestion.products.dto.UpdateProductDto;
import com.lookgestion.products.entity.Product;
import com.lookgestion.products.repository.ProductRepository;
import com.lookgestion.auth.entity.User;

@Service
public class ProductService {

  private final Logger logger = LoggerFactory.getLogger(ProductService.class);
  private final ProductRepository productRepository;

  public ProductService(ProductRepository productRepository) {
    this.productRepository = productRepository;
  }

  @Transactional
  public Map<String, Object> create(CreateProductDto dto, User user) {
    try {
      List<String> images = dto.getImages() == null ? new ArrayList<>() : dto.getImages();
      Product product = new Product();
      product.setTitle(dto.getTitle());
      product.setDescription(dto.getDescription());
      product.setPrice(dto.getPrice() == null ? 0.0 : dto.getPrice());
      product.setSlug(dto.getSlug());
      product.setStock(dto.getStock() == null ? 0 : dto.getStock());
      product.setSizes(dto.getSizes());
      product.setGender(dto.getGender());
      product.setTags(dto.getTags() == null ? new ArrayList<>() : dto.getTags());
      product.setUser(user);
      product.setImages(images);
      productRepository.save(product);
      Map<String, Object> result = new HashMap<>();
      result.put("id", product.getId());
      result.put("title", product.getTitle());
      result.put("description", product.getDescription());
      result.put("price", product.getPrice());
      result.put("slug", product.getSlug());
      result.put("stock", product.getStock());
      result.put("sizes", product.getSizes());
      result.put("gender", product.getGender());
      result.put("tags", product.getTags());
      result.put("images", images);
      return result;
    } catch (Exception e) {
      this.handleDBExceptions(e);
      return null;
    }
  }

  public List<Map<String, Object>> findAll(Integer limit, Integer offset) {
    int l = (limit == null) ? 10 : limit;
    int o = (offset == null) ? 0 : offset;
    int page = o / l;
    org.springframework.data.domain.Page<Product> pageRes = productRepository
        .findAll(org.springframework.data.domain.PageRequest.of(page, l));
    List<Product> products = pageRes.getContent();
    return products.stream().map(p -> {
      Map<String, Object> m = new HashMap<>();
      m.put("id", p.getId());
      m.put("title", p.getTitle());
      m.put("description", p.getDescription());
      m.put("price", p.getPrice());
      m.put("slug", p.getSlug());
      m.put("stock", p.getStock());
      m.put("sizes", p.getSizes());
      m.put("gender", p.getGender());
      m.put("tags", p.getTags());
      List<String> imgs = p.getImages() == null ? new ArrayList<>() : p.getImages();
      m.put("images", imgs);
      return m;
    }).collect(Collectors.toList());
  }

  public Product findOne(String term) {
    try {
      java.util.UUID id = java.util.UUID.fromString(term);
      Optional<Product> opt = productRepository.findById(id);
      return opt.orElse(null);
    } catch (IllegalArgumentException ex) {
    }
    Optional<Product> bySlug = productRepository.findByTitleOrSlug(term.toUpperCase(), term.toLowerCase());
    return bySlug.orElse(null);
  }

  public Map<String, Object> findOnePlain(String term) {
    Product p = findOne(term);
    if (p == null)
      throw new org.springframework.web.server.ResponseStatusException(org.springframework.http.HttpStatus.NOT_FOUND,
          "Product with " + term + " not found");
    Map<String, Object> m = new HashMap<>();
    m.put("id", p.getId());
    m.put("title", p.getTitle());
    m.put("description", p.getDescription());
    m.put("price", p.getPrice());
    m.put("slug", p.getSlug());
    m.put("stock", p.getStock());
    m.put("sizes", p.getSizes());
    m.put("gender", p.getGender());
    m.put("tags", p.getTags());
    List<String> imgs = p.getImages() == null ? new ArrayList<>() : p.getImages();
    m.put("images", imgs);
    return m;
  }

  @Transactional
  public Map<String, Object> update(java.util.UUID id, UpdateProductDto dto, User user) {
    try {
      Optional<Product> opt = productRepository.findById(id);
      if (opt.isEmpty())
        throw new org.springframework.web.server.ResponseStatusException(org.springframework.http.HttpStatus.NOT_FOUND,
            "Product with id: " + id + " not found");
      Product product = opt.get();
      if (dto.getTitle() != null)
        product.setTitle(dto.getTitle());
      if (dto.getDescription() != null)
        product.setDescription(dto.getDescription());
      if (dto.getPrice() != null)
        product.setPrice(dto.getPrice());
      if (dto.getSlug() != null)
        product.setSlug(dto.getSlug());
      if (dto.getStock() != null)
        product.setStock(dto.getStock());
      if (dto.getSizes() != null)
        product.setSizes(dto.getSizes());
      if (dto.getGender() != null)
        product.setGender(dto.getGender());
      if (dto.getTags() != null)
        product.setTags(dto.getTags());
      if (dto.getImages() != null) {
        product.setImages(dto.getImages());
      }
      product.setUser(user);
      productRepository.save(product);
      return findOnePlain(product.getId().toString());
    } catch (Exception e) {
      this.handleDBExceptions(e);
      return null;
    }
  }

  @Transactional
  public void remove(java.util.UUID id) {
    Product p = findOne(id.toString());
    if (p == null)
      throw new org.springframework.web.server.ResponseStatusException(org.springframework.http.HttpStatus.NOT_FOUND,
          "Product with id: " + id + " not found");
    productRepository.delete(p);
  }

  private void handleDBExceptions(Exception e) {
    if (e.getMessage() != null && e.getMessage().contains("duplicate")) {
      throw new org.springframework.web.server.ResponseStatusException(org.springframework.http.HttpStatus.BAD_REQUEST,
          e.getMessage());
    }
    logger.error("DB error", e);
    throw new org.springframework.web.server.ResponseStatusException(
        org.springframework.http.HttpStatus.INTERNAL_SERVER_ERROR, "Unexpected error, check server logs");
  }

  @Transactional
  public void deleteAllProducts() {
    productRepository.deleteAll();
  }
}
