package com.example.authdemo.repository;

import org.springframework.data.repository.CrudRepository;
import com.example.authdemo.model.User;

import java.util.Optional;

public interface UserRepository extends CrudRepository<User, Integer> {

    Optional<User> findByUsername(String username);
}

