package com.lookgestion.products.repository;

import com.lookgestion.products.entity.Product;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import java.util.Optional;
import java.util.UUID;

public interface ProductRepository extends JpaRepository<Product, UUID> {

  Optional<Product> findBySlug(String slug);

  @Query("SELECT p FROM products p WHERE UPPER(p.title) = :title or p.slug = :slug")
  Optional<Product> findByTitleOrSlug(@Param("title") String title, @Param("slug") String slug);
}
