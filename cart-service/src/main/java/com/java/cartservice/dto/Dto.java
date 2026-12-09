package com.java.cartservice.dto;

import java.time.LocalDateTime;

public class Dto {
    public record CartRequestDto(
            Integer userId,
            Integer productId,
            Integer quantity
    ){}
    public record CartResponseDto(
            Long id,
            Integer userId,
            Integer productId,
            Integer quantity,
            LocalDateTime addedAt
    ){}
}
