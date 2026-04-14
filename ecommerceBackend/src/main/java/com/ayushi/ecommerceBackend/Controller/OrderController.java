package com.ayushi.ecommerceBackend.Controller;

import com.ayushi.ecommerceBackend.Entity.Order;
import com.ayushi.ecommerceBackend.Entity.OrderStatus;
import com.ayushi.ecommerceBackend.Service.OrderService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.web.bind.annotation.*;

import java.util.*;

@RestController
@RequestMapping("/orders")
public class OrderController {
    @Autowired
    private OrderService orderService;

    private String getUser() {
        return SecurityContextHolder.getContext().getAuthentication().getName();
    }

    //user place order + see oders of their own
    @PreAuthorize("hasRole('USER')")
    @PostMapping("/place")
    public Order placeOrder() {
        return orderService.placeOrder(getUser());
    }
    @PreAuthorize("hasRole('USER')")
    @GetMapping
    public List<Order> getOrders() {
        return orderService.getUserOrders(getUser());
    }

    //  ADMIN = updates status
    @PreAuthorize("hasRole('ADMIN')")
    @PutMapping("/{id}/status")
    public Order updateStatus(@PathVariable String id,
                              @RequestParam OrderStatus status) {
        return orderService.updateStatus(id, status);
    }
}
