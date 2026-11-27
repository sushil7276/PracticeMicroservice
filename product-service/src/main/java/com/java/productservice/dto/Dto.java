package com.java.productservice.dto;

import java.math.BigDecimal;

public class Dto {
    public record ProductRequestDto(String name, String description, BigDecimal price, Integer stock) {
    }

    public record ProductResponseDto(Integer productId, String name, String description, BigDecimal price, Integer stock) {
    }

    public record ProductStockUpdateDto(Integer productId, Integer stock) {
    }
}
