package com.java.cartservice.repository;

import com.java.cartservice.model.CartItem;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface CartItemRepository extends JpaRepository<CartItem, Long> {
    Optional<CartItem> findByUserIdAndProductId(Integer userId, Integer productId);

    List<CartItem> findByUserId(Integer userId);

    void deleteByUserId(Integer userId);

    void deleteByUserIdAndProductId(Integer userId, Integer productId);
}
