package com.example.product_management_api.service;

import com.example.product_management_api.dto.ProductDTO;

import java.util.List;

public interface ProductService {
    ProductDTO addProduct(ProductDTO productDTO);

    List<ProductDTO> getAllProducts();

    List<ProductDTO> getProductsByCategory(String category);

    String deleteProductByName(String name);
}