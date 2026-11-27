package com.java.productservice.mapper;

import com.java.productservice.dto.Dto;
import com.java.productservice.model.Product;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface ProductMapper {

    Dto.ProductResponseDto toProductResponseDto(Product product);

    Product toProduct(Dto.ProductRequestDto productRequestDto);
}
