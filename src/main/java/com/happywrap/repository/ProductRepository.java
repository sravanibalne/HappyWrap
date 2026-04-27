package com.happywrap.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.happywrap.entity.Product;

import java.util.Optional;

@Repository
public interface ProductRepository extends JpaRepository<Product, Long> {

    /**
     * Find a product by its SKU
     * @param sku the SKU of the product
     * @return Optional containing the product if found
     */
    Optional<Product> findBySku(String sku);
}
