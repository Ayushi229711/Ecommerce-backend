package com.ayushi.ecommerceBackend.Repository;

import com.ayushi.ecommerceBackend.Entity.Order;
import org.springframework.data.mongodb.repository.MongoRepository;

import java.util.*;

public interface OrderRepository extends MongoRepository<Order, String> {

    List<Order> findByUserId(String userId);
}
