package com.ecommerce.management.service;

import java.util.List;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import com.ecommerce.management.entity.Product;

public interface ProductService {

    Product addProduct(Product product);
    Product updateProduct(Long id, Product product);
    List<Product> getAllProducts();
    List<Product> searchProducts(String name, Double minPrice, Double maxPrice);
    void deleteProduct(Long id);
    Page<Product> getProducts(Pageable pageable);
}
