package com.ayushi.ecommerceBackend.Service;

import com.ayushi.ecommerceBackend.Entity.*;
import com.ayushi.ecommerceBackend.Repository.CartRepository;
import com.ayushi.ecommerceBackend.Repository.OrderRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.*;

@Service
public class OrderService {
    @Autowired
    private CartRepository cartRepository;

    @Autowired
    private OrderRepository orderRepository;

    public Order placeOrder(String userId) {

        Cart cart = cartRepository.findByUserId(userId)
                .orElseThrow(() -> new RuntimeException("Cart is empty"));

        List<OrderItem> orderItems = new ArrayList<>();

        for (CartItem item : cart.getItems()) {
            orderItems.add(new OrderItem(item.getProductId(), item.getQuantity()));
        }

        Order order = new Order(
                null,
                userId,
                orderItems,
                OrderStatus.PLACED,
                new Date()
        );

        // save order
        Order savedOrder = orderRepository.save(order);

        // clear cart
        cartRepository.delete(cart);

        return savedOrder;
    }

    public List<Order> getUserOrders(String userId) {
        return orderRepository.findByUserId(userId);
    }

    public Order updateStatus(String orderId, OrderStatus status) {
        Order order = orderRepository.findById(orderId)
                .orElseThrow();

        order.setStatus(status);
        return orderRepository.save(order);
    }
}
