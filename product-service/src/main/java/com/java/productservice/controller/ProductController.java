package com.java.productservice.controller;

import com.java.productservice.dto.Dto;
import com.java.productservice.service.ProductService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@Slf4j
@RestController
@RequestMapping("/api/products")
@RequiredArgsConstructor
public class ProductController {

    private final ProductService productService;

    @PostMapping
    public ResponseEntity<Dto.ProductResponseDto> createProduct(@Valid @RequestBody Dto.ProductRequestDto productRequestDto) {
        log.info("Creating product: {}", productRequestDto);
        Dto.ProductResponseDto response = productService.createProduct(productRequestDto);
        return ResponseEntity.status(HttpStatus.CREATED).body(response);
    }

    @GetMapping("/{productId}")
    public ResponseEntity<Dto.ProductResponseDto> getProductById(@PathVariable Integer productId) {
        log.info("Fetching product with ID: {}", productId);
        Dto.ProductResponseDto response = productService.getProductById(productId);
        return ResponseEntity.ok(response);
    }

    @PutMapping("/update-stock")
    public ResponseEntity<Dto.ProductResponseDto> updateProductStock(@Valid @RequestBody Dto.ProductStockUpdateDto productStockUpdateDto) {
        log.info("Updating stock for product: {}", productStockUpdateDto);
        Dto.ProductResponseDto response = productService.updateProductStock(productStockUpdateDto);
        return ResponseEntity.ok(response);
    }

    @PutMapping("/{productId}")
    public ResponseEntity<Dto.ProductResponseDto> updateProduct(@PathVariable Integer productId, @Valid @RequestBody Dto.ProductRequestDto productRequestDto) {
        log.info("Updating product with ID: {} with data: {}", productId, productRequestDto);
        Dto.ProductResponseDto response = productService.updateProduct(productId, productRequestDto);
        return ResponseEntity.ok(response);
    }

    @DeleteMapping("/{productId}")
    public ResponseEntity<String> deleteProduct(@PathVariable Integer productId) {
        log.info("Deleting product with ID: {}", productId);
        productService.deleteProduct(productId);
        return ResponseEntity.status(HttpStatus.OK).body("Product deleted successfully");
    }
}
