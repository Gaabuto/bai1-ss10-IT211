package com.example.bai1.model.dto;


import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

public class CartItemDTO {

    @NotBlank(message = "userId khong duoc de trong")
    private String userId;

    @NotBlank(message = "productId khong duoc de trong")
    private String productId;

    @NotNull(message = "quantity khong duoc null")
    @Min(value = 1, message = "quantity phai lon hon 0")
    private Integer quantity;

}