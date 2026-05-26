package com.example.bai1.service;

import com.example.bai1.model.entity.CartItem;
import com.example.bai1.repository.CartItemRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
@Slf4j
public class CartItemService {

    private final CartItemRepository cartRepository;

    public CartItem addToCart(CartItem request) {

        log.info(
                "Them vao gio hang userId={}, productId={}, quantity={}",
                request.getUserId(),
                request.getProductId(),
                request.getQuantity()
        );

        if (request.getProductId().trim().isEmpty()) {

            log.warn("productId rong");
        }

        if (request.getQuantity() <= 0) {

            log.warn(
                    "quantity khong hop le={}",
                    request.getQuantity()
            );
        }

        CartItem existingItem =
                cartRepository
                        .findByUserIdAndProductId(
                                request.getUserId(),
                                request.getProductId()
                        )
                        .orElse(null);

        if (existingItem != null) {

            existingItem.setQuantity(
                    existingItem.getQuantity() + request.getQuantity()
            );

            return cartRepository.save(existingItem);
        }

        return cartRepository.save(request);
    }

    public List<CartItem> getCartByUser(String userId) {

        return cartRepository.findByUserId(userId);
    }
}