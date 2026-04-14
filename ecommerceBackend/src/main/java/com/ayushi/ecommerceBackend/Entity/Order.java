package com.ayushi.ecommerceBackend.Entity;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

import java.util.*;

@Document(collection = "orders")
@Data@NoArgsConstructor
@AllArgsConstructor
public class Order {
    @Id
    private String id;

    private String userId;
    private List<OrderItem> items;
    private OrderStatus status; // PLACED/SHIPPED/DELIVERED
    private Date createdAt;
}
