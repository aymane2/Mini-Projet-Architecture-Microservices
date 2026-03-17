package com.studinfo.jpa.jpa_test.repositories;

import com.studinfo.jpa.jpa_test.models.Product;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ProductRepository extends JpaRepository<Product, Long> {
}