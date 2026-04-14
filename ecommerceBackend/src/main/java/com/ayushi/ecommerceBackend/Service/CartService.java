package com.ayushi.ecommerceBackend.Service;

import com.ayushi.ecommerceBackend.Entity.Cart;
import com.ayushi.ecommerceBackend.Entity.CartItem;
import com.ayushi.ecommerceBackend.Repository.CartRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.redis.core.RedisTemplate;
import org.springframework.stereotype.Service;

import java.util.*;


@Service
public class CartService {
    @Autowired
    private CartRepository cartRepository;
    @Autowired
    private RedisTemplate<String, Object> redisTemplate;


    public Cart addToCart(String userId, String productId, int quantity) {

        Cart cart = cartRepository.findByUserId(userId)
                .orElse(new Cart(null, userId, new ArrayList<>()));

        Optional<CartItem> existingItem = cart.getItems().stream()
                .filter(item -> item.getProductId().equals(productId))
                .findFirst();

        if (existingItem.isPresent()) {
            existingItem.get().setQuantity(existingItem.get().getQuantity() + quantity);
        } else {
            cart.getItems().add(new CartItem(productId, quantity));
        }

        Cart savedCart =  cartRepository.save(cart);
        redisTemplate.opsForValue().set(userId, savedCart);//upate redis

        return savedCart;

    }

    public Cart getCart(String userId) {
//        return cartRepository.findByUserId(userId)
//                .orElse(new Cart(null, userId, new ArrayList<>()));

        Cart cart = (Cart) redisTemplate.opsForValue().get(userId);
        //cache hit
        if (cart != null) {
            System.out.println("Fetched from Redis ⚡");
            return cart;
        }

        // cahche miss , look in DB
        cart = cartRepository.findByUserId(userId)
                .orElse(new Cart(null, userId, new ArrayList<>()));

        redisTemplate.opsForValue().set(userId, cart);

        return cart;
    }

    public Cart removeFromCart(String userId, String productId) {
        Cart cart = cartRepository.findByUserId(userId).orElseThrow();

        cart.getItems().removeIf(item -> item.getProductId().equals(productId));
        redisTemplate.delete(userId);

        return cartRepository.save(cart);

    }

    public void clearCart(String userId) {
        cartRepository.findByUserId(userId).ifPresent(cartRepository::delete);
        redisTemplate.delete(userId);
    }
}
