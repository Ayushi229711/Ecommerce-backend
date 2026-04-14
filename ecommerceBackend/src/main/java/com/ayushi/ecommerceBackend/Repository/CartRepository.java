package com.ayushi.ecommerceBackend.Repository;

import com.ayushi.ecommerceBackend.Entity.Cart;
import org.springframework.data.mongodb.repository.MongoRepository;

import java.util.Optional;

public interface CartRepository extends MongoRepository<Cart,String> {

    Optional<Cart> findByUserId(String userId);
}
