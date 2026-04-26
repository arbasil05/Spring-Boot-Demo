package com.example.notes.model;

import org.springframework.data.annotation.Id;
import org.springframework.data.relational.core.mapping.Column;
import org.springframework.data.relational.core.mapping.Table;
import jakarta.validation.constraints.NotBlank;

@Table("users")
public class User {

    @Id
    @Column("id")
    public Integer id;

    @NotBlank(message = "Title is required")
    public String username;

    @NotBlank(message = "Content is required")
    public String password;

}
