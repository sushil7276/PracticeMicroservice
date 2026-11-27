package com.java.productservice.serviceImpl;

import com.java.productservice.dto.Dto.ProductResponseDto;
import com.java.productservice.dto.Dto.ProductRequestDto;
import com.java.productservice.dto.Dto.ProductStockUpdateDto;
import com.java.productservice.exception.NotFoundException;
import com.java.productservice.mapper.ProductMapper;
import com.java.productservice.model.Product;
import com.java.productservice.repository.ProductRepository;
import com.java.productservice.service.ProductService;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.BeanUtils;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;

@Service
@RequiredArgsConstructor
public class ProductServiceImpl implements ProductService {

    private final ProductRepository productRepository;
    private final ProductMapper productMapper;

    @Override
    public ProductResponseDto createProduct(ProductRequestDto productRequestDto) {
        Product product = productMapper.toProduct(productRequestDto);
        Product productDB = productRepository.save(product);
        return productMapper.toProductResponseDto(productDB);
    }

    @Override
    public ProductResponseDto getProductById(Integer productId) {
        return productMapper.toProductResponseDto(find(productId));
    }

    @Override
    public ProductResponseDto updateProductStock(ProductStockUpdateDto productStockUpdateDto) {
        Product product = find(productStockUpdateDto.productId());

        if (productStockUpdateDto.stock() < 0) {
            throw new IllegalArgumentException("Stock cannot be negative");
        }

        if (productStockUpdateDto.stock() < product.getStock()) {
            throw new IllegalArgumentException("Stock cannot be decreased");
        }

        product.setStock(productStockUpdateDto.stock());
        productRepository.save(product);
        return productMapper.toProductResponseDto(product);
    }

    @Override
    public ProductResponseDto updateProduct(Integer productId, ProductRequestDto productRequestDto) {
        Product product = find(productId);
        product.setName(productRequestDto.name());
        product.setDescription(productRequestDto.description());
        product.setPrice(productRequestDto.price());

        if (productRequestDto.stock() < 0) {
            throw new IllegalArgumentException("Stock cannot be negative");
        }

        product.setStock(productRequestDto.stock());
        Product productDB = productRepository.save(product);
        return productMapper.toProductResponseDto(productDB);
    }

    @Override
    public void deleteProduct(Integer productId) {
        Product product = find(productId);// Ensure the product exists before deletion
        productRepository.delete(product);
    }

    private Product find(Integer productId) {
        return productRepository.findById(productId)
                .orElseThrow(() -> new NotFoundException("Product not found with id: " + productId));
    }
}
