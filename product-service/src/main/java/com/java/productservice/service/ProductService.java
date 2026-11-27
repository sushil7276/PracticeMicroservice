package com.java.productservice.service;

import com.java.productservice.dto.Dto;

public interface ProductService {
    Dto.ProductResponseDto createProduct(Dto.ProductRequestDto productRequestDto);

    Dto.ProductResponseDto getProductById(Integer productId);

    Dto.ProductResponseDto updateProductStock(Dto.ProductStockUpdateDto productStockUpdateDto);

    Dto.ProductResponseDto updateProduct(Integer productId, Dto.ProductRequestDto productRequestDto);

    void deleteProduct(Integer productId);
}
