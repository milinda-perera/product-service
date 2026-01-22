package com.milinda.mos.productservice.repository;

import com.milinda.mos.productservice.model.Product;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ProductRepository extends JpaRepository<Product, Long> {
}
