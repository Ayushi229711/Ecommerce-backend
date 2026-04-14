package com.ayushi.ecommerceBackend.Service;

import com.ayushi.ecommerceBackend.Entity.CartItem;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.redis.core.RedisTemplate;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@Service
public class RedisCartService {
    @Autowired
    private RedisTemplate<String, Object> redisTemplate;

    private String getKey(String userId) {
        return "cart:" + userId;
    }

    public List<CartItem> getCart(String userId) {
        List<CartItem> cart = (List<CartItem>) redisTemplate.opsForValue().get(getKey(userId));
        return cart != null ? cart : new ArrayList<>();
    }

    public List<CartItem> addToCart(String userId, String productId, int quantity) {

        List<CartItem> cart = getCart(userId);

        Optional<CartItem> existing = cart.stream()
                .filter(item -> item.getProductId().equals(productId))
                .findFirst();

        if (existing.isPresent()) {
            existing.get().setQuantity(existing.get().getQuantity() + quantity);
        } else {
            cart.add(new CartItem(productId, quantity));
        }

        redisTemplate.opsForValue().set(getKey(userId), cart);
        return cart;
    }

    public List<CartItem> removeFromCart(String userId, String productId) {

        List<CartItem> cart = getCart(userId);

        cart.removeIf(item -> item.getProductId().equals(productId));

        redisTemplate.opsForValue().set(getKey(userId), cart);
        return cart;
    }

    public void clearCart(String userId) {
        redisTemplate.delete(getKey(userId));
    }
}
