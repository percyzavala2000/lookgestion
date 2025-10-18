package com.lookgestion.seed;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.lookgestion.auth.entity.User;
import com.lookgestion.auth.repository.UserRepository;
import com.lookgestion.products.entity.Product;
import com.lookgestion.products.repository.ProductRepository;

import java.util.List;

@Service
public class SeedService {

  private final UserRepository userRepository;
  private final ProductRepository productRepository;

  public SeedService(UserRepository userRepository, ProductRepository productRepository) {
    this.userRepository = userRepository;
    this.productRepository = productRepository;
  }

  @Transactional
  public void seedAll() {
    if (userRepository.findByEmail("admin@lookgestion.test").isEmpty()) {
      User u = new User();
      u.setEmail("admin@lookgestion.test");
      u.setFullName("Admin User");
      u.setPassword("$2a$10$Dl6j5JxJxM2xkVfE0z/3MOKsQXzE/6b9z0QvY8Qbq5G9QvL9jK1eG"); // bcrypt placeholder
      u.setRoles(List.of("admin"));
      userRepository.save(u);
    }

    if (productRepository.count() == 0) {
      Product p = new Product();
      p.setTitle("Example Shirt");
      p.setDescription("A seeded product");
      p.setPrice(29.99);
      p.setSizes(List.of("M", "L"));
      p.setGender("unisex");
      p.setTags(List.of("shirt", "casual"));
      p.setImages(List.of());
      productRepository.save(p);
    }
  }
}
