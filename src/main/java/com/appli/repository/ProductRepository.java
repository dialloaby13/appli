package com.appli.repository;

import com.appli.entity.Product;
import org.springframework.data.jpa.repository.JpaRepository;

import java.math.BigDecimal;
import java.util.List;
import java.util.Optional;

public interface ProductRepository extends JpaRepository<Product, Long> {

    Optional<Product> findByReference(String reference);

    List<Product> findByNameContainingIgnoreCase(String name);

    List<Product> findByPriceBetween(
            BigDecimal minPrice,
            BigDecimal maxPrice
    );

    List<Product> findByStockGreaterThan(int stock);

    List<Product> findByStockLessThanEqual(int stock);

    boolean existsByReference(String reference);
}
