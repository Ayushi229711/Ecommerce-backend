package com.ayushi.ecommerceBackend.Repository;

import com.ayushi.ecommerceBackend.Entity.User;
import org.springframework.data.mongodb.repository.MongoRepository;

import java.util.Optional;

public interface UserRepository extends MongoRepository<User,String> {
    Optional<User> findByUsername(String username);
}
