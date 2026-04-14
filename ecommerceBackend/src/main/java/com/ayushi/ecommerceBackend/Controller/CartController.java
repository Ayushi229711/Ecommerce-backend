package com.ayushi.ecommerceBackend.Controller;

import com.ayushi.ecommerceBackend.Entity.Cart;
import com.ayushi.ecommerceBackend.Entity.CartItem;
import com.ayushi.ecommerceBackend.Service.CartService;
import com.ayushi.ecommerceBackend.Service.RedisCartService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("cart")
public class CartController {
//    @Autowired
//    private CartService cartService;
    @Autowired
    private RedisCartService cartService;

    private String getUser() {
        return SecurityContextHolder.getContext().getAuthentication().getName();
    }

    @PostMapping("/add")
    public List<CartItem> addToCart(@RequestParam String productId,
                                    @RequestParam int quantity) {

        return cartService.addToCart(getUser(), productId, quantity);
    }

    @GetMapping
    public List<CartItem> getCart() {
        return cartService.getCart(getUser());
    }

    @DeleteMapping("/remove")
    public List<CartItem> remove(@RequestParam String productId) {
        return cartService.removeFromCart(getUser(), productId);
    }

    @DeleteMapping("/clear")
    public String clear() {
        cartService.clearCart(getUser());
        return "Cart cleared";
    }
}
