package com.example.product_management.service;

import com.example.product_management.entity.Product;
import org.springframework.data.domain.Sort;
import java.math.BigDecimal;
import java.util.List;
import java.util.Optional;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Page;

public interface ProductService {
    
    List<Product> getAllProducts();
    
    Optional<Product> getProductById(Long id);
    
    Product saveProduct(Product product);
    
    void deleteProduct(Long id);
    
    List<Product> searchProducts(String keyword);
    
    List<Product> getProductsByCategory(String category);
    
   Page<Product> advancedSearch(String name, String category, BigDecimal minPrice, BigDecimal maxPrice, Pageable pageable);

   List<String> getAllCategories();

   List<Product> getAllProducts(Sort sort);

   long countProductsByCategory(String category);

    BigDecimal getTotalInventoryValue();

    BigDecimal getAverageProductPrice();
    
    List<Product> getLowStockProducts(int threshold);
}
