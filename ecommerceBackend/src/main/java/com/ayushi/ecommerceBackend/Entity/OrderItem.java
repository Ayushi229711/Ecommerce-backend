package com.ayushi.ecommerceBackend.Entity;

import lombok.*;
@Data
@NoArgsConstructor
@AllArgsConstructor
public class OrderItem {

    private String productId;
    private int quantity;
}
