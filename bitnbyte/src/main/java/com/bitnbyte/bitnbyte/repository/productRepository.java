package com.bitnbyte.bitnbyte.repository;

import com.bitnbyte.bitnbyte.entity.Product;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface productRepository extends JpaRepository<Product, Long> {
}
