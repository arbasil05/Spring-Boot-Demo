package com.basil.notes.repository;

import org.springframework.data.repository.CrudRepository;

import com.basil.notes.model.User;

public interface UserRepository extends CrudRepository<User, Integer> {
    User findByEmail(String email);
}
