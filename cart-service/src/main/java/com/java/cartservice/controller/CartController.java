package com.java.cartservice.controller;

import com.java.cartservice.dto.Dto;
import com.java.cartservice.service.CartService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RequiredArgsConstructor
@RestController
@RequestMapping("/api/cart")
public class CartController {

    private final CartService cartService;

    @PostMapping("/add")
    public Dto.CartResponseDto addToCart(@RequestBody Dto.CartRequestDto cartRequestDto) {
        return cartService.addToCart(cartRequestDto);
    }

    @GetMapping("/{userId}")
    public List<Dto.CartResponseDto> getCartItemsByUserId(@PathVariable Integer userId) {
        return cartService.getCartItemsByUserId(userId);
    }

    @DeleteMapping("/remove/{userId}/{productId}")
    public String removeCartItem(@PathVariable Integer userId, @PathVariable Integer productId) {
        return cartService.removeCartItem(userId, productId);
    }

    @PutMapping("/update")
    public Dto.CartResponseDto updateCartItemQuantity(@RequestBody Dto.CartRequestDto cartRequestDto) {
        return cartService.updateCartItemQuantity(cartRequestDto);
    }

    @DeleteMapping("/clear/{userId}")
    public String clearCartByUserId(@PathVariable Integer userId) {
        return cartService.clearCartByUserId(userId);
    }
}
