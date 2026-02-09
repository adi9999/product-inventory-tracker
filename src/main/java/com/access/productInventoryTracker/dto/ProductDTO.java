package com.access.productInventoryTracker.dto;

public record ProductDTO(
        Long id,
        String name,
        double price,
        String category,
        boolean available
) {}

