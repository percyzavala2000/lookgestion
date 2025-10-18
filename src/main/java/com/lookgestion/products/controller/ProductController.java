package com.lookgestion.products.controller;

import org.springframework.web.bind.annotation.*;
import org.springframework.validation.annotation.Validated;
import jakarta.validation.Valid;
import java.util.*;
import org.springframework.security.core.annotation.AuthenticationPrincipal;

import com.lookgestion.products.dto.CreateProductDto;
import com.lookgestion.products.dto.UpdateProductDto;
import com.lookgestion.products.service.ProductService;
import com.lookgestion.auth.security.CustomUserDetails;

@RestController
@RequestMapping("/api/products")
@Validated
public class ProductController {

  private final ProductService productService;

  public ProductController(ProductService productService) {
    this.productService = productService;
  }

  // Público
  @GetMapping
  public List<Map<String, Object>> findAll(@RequestParam(required = false) Integer limit,
      @RequestParam(required = false) Integer offset) {
    return productService.findAll(limit, offset);
  }

  // Público
  @GetMapping("/{term}")
  public Map<String, Object> findOne(@PathVariable String term) {
    return productService.findOnePlain(term);
  }

  // USER y ADMIN
  @PostMapping
  public Map<String, Object> create(@Valid @RequestBody CreateProductDto dto,
      @AuthenticationPrincipal CustomUserDetails userDetails) {
    return productService.create(dto, userDetails == null ? null : userDetails.getUser());
  }

  // Solo ADMIN
  @PatchMapping("/{id}")
  public Map<String, Object> update(@PathVariable String id, @RequestBody UpdateProductDto dto,
      @AuthenticationPrincipal CustomUserDetails userDetails) {
    java.util.UUID uuid = java.util.UUID.fromString(id);
    return productService.update(uuid, dto, userDetails == null ? null : userDetails.getUser());
  }

  // Solo ADMIN
  @DeleteMapping("/{id}")
  public void delete(@PathVariable String id) {
    java.util.UUID uuid = java.util.UUID.fromString(id);
    productService.remove(uuid);
  }
}
