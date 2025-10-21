package com.example.Product.Management.System.service;

import com.example.Product.Management.System.dto.ProductDTO;
import com.example.Product.Management.System.model.Product;
import java.util.List;

public interface ProductService {
    Product addProduct(ProductDTO productDTO);
    List<Product> getAllProducts();
    List<Product> searchProducts(String name);
    void deleteProductByName(String name);
    List<Product> getProductsByCategory(String category);
}
