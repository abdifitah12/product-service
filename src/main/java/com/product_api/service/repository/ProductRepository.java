package com.product_api.service.repository;



 import com.product_api.service.entity.Product;
 import com.product_api.service.entity.ProductStatus;
 import org.springframework.data.domain.Page;
 import org.springframework.data.jpa.repository.JpaRepository;
 import org.springframework.data.domain.Pageable;

 import java.math.BigDecimal;
 import java.util.List;

public interface ProductRepository extends JpaRepository<Product, Long> {

    List<Product> findByStatus(ProductStatus status);



    List<Product> findByCategoryIgnoreCase(String category);

    List<Product> findByNameContainingIgnoreCase(String name);

    Page<Product> findByStatus(ProductStatus status, Pageable pageable);


    List<Product> findByPriceBetween(
            BigDecimal minPrice,
            BigDecimal maxPrice
    );
}