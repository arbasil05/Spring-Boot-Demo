package com.example.authdemo.model;

import org.springframework.data.annotation.Id;
import org.springframework.data.relational.core.mapping.Table;

@Table("users")
public class User {

    @Id
    public Integer id;

    public String username;
    public String password;
}
