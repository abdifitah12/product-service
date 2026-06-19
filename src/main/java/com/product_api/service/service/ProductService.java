package com.product_api.service.service;



import com.product_api.service.dto.ProductRequest;
import com.product_api.service.dto.ProductResponse;
import org.springframework.data.domain.Page;

import java.math.BigDecimal;
import java.util.List;

public interface ProductService {

    ProductResponse createProduct(ProductRequest request);

    List<ProductResponse> getAllProducts();



    ProductResponse getProductById(Long id);

    ProductResponse updateProduct(Long id, ProductRequest request);

    ProductResponse toggleAvailability(Long id);

    List<ProductResponse> searchByName(String name);

    List<ProductResponse> getByCategory(String category);

    Page<ProductResponse> getAllProducts(int page, int size, String sortBy, String direction);
    List<ProductResponse> getByPriceRange(
            BigDecimal minPrice,
            BigDecimal maxPrice
    );

}