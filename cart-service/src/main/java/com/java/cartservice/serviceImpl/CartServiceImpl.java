package com.java.cartservice.serviceImpl;

import com.java.cartservice.dto.Dto;
import com.java.cartservice.exception.NotFoundException;
import com.java.cartservice.model.CartItem;
import com.java.cartservice.repository.CartItemRepository;
import com.java.cartservice.service.CartService;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.BeanUtils;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class CartServiceImpl implements CartService {

    private final CartItemRepository cartItemRepository;

    @Override
    public Dto.CartResponseDto addToCart(Dto.CartRequestDto cartRequestDto) {
        // TODO: product service call to fetch product info.
        // Rest template or WebClient

        // TODO: user service call to fetch user info.

        CartItem cartItem = convertToEntity(cartRequestDto);
        CartItem cartDB = cartItemRepository.save(cartItem);
        return convertToDto(cartDB);
    }

    private CartItem convertToEntity(Dto.CartRequestDto cartRequestDto) {
        CartItem cartItem = new CartItem();
        BeanUtils.copyProperties(cartRequestDto, cartItem);
        return cartItem;
    }

    private Dto.CartResponseDto convertToDto(CartItem cartItem) {

        return new Dto.CartResponseDto(
                cartItem.getId(),
                cartItem.getUserId(),
                cartItem.getProductId(),
                cartItem.getQuantity(),
                cartItem.getAddedAt()
        );
    }

    @Override
    public List<Dto.CartResponseDto> getCartItemsByUserId(Integer userId) {

        return cartItemRepository.findByUserId(userId)
                .stream()
                .map(this::convertToDto)
                .toList();
    }

    @Override
    @Transactional
    public String removeCartItem(Integer userId, Integer productId) {
        // TODO: product service call to fetch product info.
        // Rest template or WebClient

        // TODO: user service call to fetch user info.
        cartItemRepository.deleteByUserIdAndProductId(userId, productId);
        return "Cart item removed for userId: " + userId + " and productId: " + productId;

    }

    @Override
    public Dto.CartResponseDto updateCartItemQuantity(Dto.CartRequestDto cartRequestDto) {

        CartItem cartItem = cartItemRepository.findByUserIdAndProductId(cartRequestDto.userId(), cartRequestDto.productId())
                .orElseThrow(() -> new NotFoundException("Cart item not found for userId: " + cartRequestDto.userId() + " and productId: " + cartRequestDto.productId()));
        cartItem.setQuantity(cartRequestDto.quantity());
        CartItem updatedCartItem = cartItemRepository.save(cartItem);

        return convertToDto(updatedCartItem);
    }

    @Override
    @Transactional
    public String clearCartByUserId(Integer userId) {
        // TODO: user service call to fetch user info.
        cartItemRepository.deleteByUserId(userId);
        return "Cart cleared for userId: " + userId;
    }
}
