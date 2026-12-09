package com.java.cartservice.service;

import com.java.cartservice.dto.Dto;

import java.util.List;

public interface CartService {
    Dto.CartResponseDto addToCart(Dto.CartRequestDto cartRequestDto);

    List<Dto.CartResponseDto> getCartItemsByUserId(Integer userId);

    String removeCartItem(Integer userId, Integer productId);

    Dto.CartResponseDto updateCartItemQuantity(Dto.CartRequestDto cartRequestDto);

    String clearCartByUserId(Integer userId);
}
