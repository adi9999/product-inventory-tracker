package com.access.productInventoryTracker.service;

import com.access.productInventoryTracker.dto.ProductDTO;

import java.util.List;

public sealed interface ProductService permits ProductServiceImpl {

    /**
     * Retrieve list of all products.
     * * @return A list of all available products.
     */
    List<ProductDTO> getAllProducts();

    /**
     * Filter products by their specific category.
     * * @param category The name of the category to filter by (e.g., "Electronics").
     * @return A list of products belonging to the specified category.
     */
    List<ProductDTO> getProductsByCategory(String category);

    /**
     * Find products within a specific price range.
     * @param min The minimum price (inclusive).
     * @param max The maximum price (inclusive).
     * @return A list of products that fall within the price range.
     */
    List<ProductDTO> getProductsByPriceRange(double min, double max);

    /**
     * Filter products based on whether they are currently in stock.
     * @param available True to find items in stock, false for out-of-stock items.
     * @return A list of products matching the availability status.
     */
    List<ProductDTO> getProductsByAvailability(boolean available);

}
