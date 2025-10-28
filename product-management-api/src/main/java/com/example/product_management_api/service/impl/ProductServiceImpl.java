package com.example.product_management_api.service.impl;

import com.example.product_management_api.dto.ProductDTO;
import com.example.product_management_api.entity.Product;
import com.example.product_management_api.repository.ProductRepository;
import com.example.product_management_api.service.ProductService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class ProductServiceImpl implements ProductService {

    @Autowired
    private ProductRepository productRepository;

    @Override
    public ProductDTO addProduct(ProductDTO dto) {
        Product product = new Product();
        product.setProductName(dto.getProductName());
        product.setCategory(dto.getCategory());
        product.setPrice(dto.getPrice());
        product.setQuantity(dto.getQuantity());
        productRepository.save(product);
        return dto;
    }

    @Override
    public List<ProductDTO> getAllProducts() {
        return productRepository.findAll().stream()
                .map(p -> {
                    ProductDTO dto = new ProductDTO();
                    dto.setProductName(p.getProductName());
                    dto.setCategory(p.getCategory());
                    dto.setPrice(p.getPrice());
                    dto.setQuantity(p.getQuantity());
                    return dto;
                })
                .collect(Collectors.toList());
    }

    @Override
    public List<ProductDTO> getProductsByCategory(String category) {
        return productRepository.findByCategoryIgnoreCase(category).stream()
                .map(p -> {
                    ProductDTO dto = new ProductDTO();
                    dto.setProductName(p.getProductName());
                    dto.setCategory(p.getCategory());
                    dto.setPrice(p.getPrice());
                    dto.setQuantity(p.getQuantity());
                    return dto;
                })
                .collect(Collectors.toList());
    }

    @Override
    public String deleteProductByName(String name) {
        Product product = productRepository.findByProductNameIgnoreCase(name);
        if (product != null) {
            productRepository.delete(product);
            return "Product deleted successfully";
        } else {
            return "Product not found";
        }
    }
}
