package com.access.productInventoryTracker.service;

import com.access.productInventoryTracker.dto.ProductDTO;
import com.access.productInventoryTracker.model.Product;
import com.access.productInventoryTracker.repository.ProductRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.Arrays;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
public class ProductServiceTest {

    @Mock
    private ProductRepository productRepository;

    @InjectMocks
    private ProductServiceImpl productService;

    private List<Product> mockProducts;

    @BeforeEach
    public void setupMockProducts() {
            mockProducts = Arrays.asList(
            new Product(1L, "Laptop", 1500.0, "Electronics", true),
            new Product(2L, "Smartphone", 800.0, "Electronics", false),
            new Product(3L, "Coffee Maker", 100.0, "Home Appliances", true),
            new Product(4L, "Blender", 150.0, "Home Appliances", true),
            new Product(5L, "T-Shirt", 30.0, "Apparel", true),
            new Product(6L, "Jeans", 45.0, "Apparel", true),
            new Product(7L, "Desk Lamp", 89.99, "Home Appliances", false),
            new Product(8L, "Wall Art", 120.0, "Home Decor", true),
            new Product(9L, "Sneakers", 75.0, "Apparel", true),
            new Product(10L, "Wristwatch", 250.0, "Accessories", false),
            new Product(11L, "Backpack", 60.0, "Accessories", true),
            new Product(12L, "Microwave Oven", 99.0, "Home Appliances", false),
            new Product(13L, "Floor Rug", 150.0, "Home Decor", true),
            new Product(14L, "Speaker", 300.0, "Electronics", true),
            new Product(15L, "E-reader", 200.0, "Electronics", false),
            new Product(16L, "Gaming Console", 499.99, "Electronics", true),
            new Product(17L, "Office Chair", 220.0, "Office Supplies", true),
            new Product(18L, "Pen Set", 29.99, "Office Supplies", true),
            new Product(19L, "Mountain Bike", 489.0, "Outdoor", true),
            new Product(20L, "Camping Tent", 270.0, "Outdoor", false)
        );

        when(productRepository.findAll()).thenReturn(mockProducts);
    }

    @Test
    @DisplayName("Mapping: Category casing should be preserved in DTO")
    void getProductsByCategory_ShouldPreserveOriginalCategoryCasing() {
        List<ProductDTO> result = productService.getProductsByCategory("Electronics");
        assertFalse(result.isEmpty(), "Result should not be empty");
        ProductDTO dto = result.get(0);
        assertEquals("Electronics", dto.category(),
                "DTO category should preserve original casing and not be lower cased");
        assertNotEquals("electronics", dto.category(),
                "DTO category should preserve original casing and not be lower cased");
    }

    @Test
    @DisplayName("Category Filter: Should ignore case and whitespace")
    void getProductsByCategory_ShouldIgnoreCaseAndTrim() {
        List<ProductDTO> result = productService.getProductsByCategory("  elecTronics ");
        assertEquals(5, result.size());
        assertTrue(result.stream().allMatch(p -> p.category().equals("Electronics")));
    }


    @Test
    @DisplayName("Category Filter: Should return Electronics only")
    void getProductsByCategory_ShouldFilterCorrectly() {
        List<ProductDTO> result = productService.getProductsByCategory("electronics");
        assertEquals(5, result.size());
        assertTrue(result.stream().allMatch(p -> p.category().equals("Electronics")));
        assertFalse(result.stream().allMatch(p -> p.category().equals("Custom")));
    }

    @Test
    @DisplayName("Category Filter: Should return empty list if category not found")
    void getProductsByCategory_CategoryNotFound() {
        List<ProductDTO> result = productService.getProductsByCategory("Toys");
        assertTrue(result.isEmpty());
    }



    @Test
    @DisplayName("Price Range Filter: Should return items between 40 and 100")
    void getProductsByPriceRange_ShouldFilterCorrectly() {
        List<ProductDTO> result = productService.getProductsByPriceRange(40.0, 100.0);
        assertEquals(6, result.size());
    }

    @Test
    @DisplayName("Price Range: Should return empty list when no products in range")
    void getProductsByPriceRange_NoMatches() {
        List<ProductDTO> result = productService.getProductsByPriceRange(5000.0, 6000.0);
        assertTrue(result.isEmpty());
    }

    @Test
    @DisplayName("Price Range: Should include min and max boundaries - Edge Case")
    void getProductsByPriceRange_ShouldIncludeBoundaries() {
        List<ProductDTO> result = productService.getProductsByPriceRange(30.0, 150.0);
        assertEquals(10, result.size());
        assertTrue(result.stream().allMatch(p -> p.price() >= 30 && p.price() <= 150));
    }


    @Test
    @DisplayName("UnAvailability Filter: Should return only unavailable items")
    void getProductsByAvailability_False_ShouldReturnUnavailable() {
        List<ProductDTO> result = productService.getProductsByAvailability(false);
        assertEquals(6, result.size());
        assertFalse(result.get(0).available());
    }

    @Test
    @DisplayName("Availability Filter: Should return only available items")
    void getProductsByAvailability_False_ShouldReturnAvailable() {
        List<ProductDTO> result = productService.getProductsByAvailability(true);
        assertEquals(14, result.size());
        assertTrue(result.get(0).available());
    }

    @Test
    @DisplayName("Safety Check: Should return empty list if findAll returns null")
    void getAllProducts_NullRepositoryResponse_ShouldReturnEmptyList() {
        // Override the @BeforeEach stub for this specific test
        when(productRepository.findAll()).thenReturn(null);

        List<ProductDTO> result = productService.getAllProducts();
        assertNotNull(result);
        assertTrue(result.isEmpty());
    }

    @Test
    @DisplayName("Availability Filter: Should return empty when none match")
    void getProductsByAvailability_NoneMatch() {
        // Explicitly set all to True
        when(productRepository.findAll()).thenReturn(
                mockProducts.stream().map(p -> {
                    p.setAvailable(true);
                    return p;
                }).toList()
        );

        // Check for False
        List<ProductDTO> result = productService.getProductsByAvailability(false);
        assertTrue(result.isEmpty());
    }


}