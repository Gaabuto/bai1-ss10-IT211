package com.example.bai1.controller;

import com.example.bai1.model.entity.CartItem;
import com.example.bai1.service.CartItemService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/cart")
@RequiredArgsConstructor
public class CartController {

    private final CartItemService cartService;

    @PostMapping("/add")
    public ResponseEntity<CartItem> addToCart(
            @Valid @RequestBody CartItem cartItem
    ) {

        return ResponseEntity.ok(
                cartService.addToCart(cartItem)
        );
    }

    @GetMapping("/{userId}")
    public ResponseEntity<List<CartItem>> getCart(
            @PathVariable String userId
    ) {

        return ResponseEntity.ok(
                cartService.getCartByUser(userId)
        );
    }
}