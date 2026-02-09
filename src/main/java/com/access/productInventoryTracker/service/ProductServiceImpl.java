package com.access.productInventoryTracker.service;

import com.access.productInventoryTracker.dto.ProductDTO;
import com.access.productInventoryTracker.model.Product;
import com.access.productInventoryTracker.repository.ProductRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public final class ProductServiceImpl implements ProductService {
    private final ProductRepository productRepository;

    public ProductServiceImpl(ProductRepository productRepository) {
        this.productRepository = productRepository;
    }

    // Helper method to convert Product to ProductDTO
    private ProductDTO convertToDTO(Product product) {
        return new ProductDTO(
                product.getId(),
                product.getName(),
                product.getPrice(),
                product.getCategory(),
                product.isAvailable()
        );
    }

    // Get all products as DTOs
    public List<ProductDTO> getAllProducts() {
        return Optional.ofNullable(productRepository.findAll())
                .orElse(List.of())
                .stream()
                .map(this::convertToDTO)
                .toList();
    }

    public List<ProductDTO> getProductsByCategory(String category) {

        if (category == null || category.isBlank()) {
            return List.of();
        }

        return productRepository.findAll().stream()
                .filter(p -> p.getCategory().equalsIgnoreCase(category.trim()))
                .map(this::convertToDTO)
                .toList();
    }

    public List<ProductDTO> getProductsByPriceRange(double min, double max) {

        if (min > max) {
            return List.of();
        }

        return productRepository.findAll().stream()
                .filter(p -> p.getPrice() >= min && p.getPrice() <= max)
                .map(this::convertToDTO)
                .toList();
    }

    public List<ProductDTO> getProductsByAvailability(boolean available) {
        return productRepository.findAll().stream()
                .filter(p -> p.isAvailable() == available)
                .map(this::convertToDTO)
                .toList();
    }
}
