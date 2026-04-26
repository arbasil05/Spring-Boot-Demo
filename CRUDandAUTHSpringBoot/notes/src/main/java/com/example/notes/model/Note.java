package com.example.notes.model;

import org.springframework.data.annotation.Id;
import org.springframework.data.relational.core.mapping.Table;

import jakarta.validation.constraints.NotBlank;

@Table("notes")
public class Note {

    @Id
    public Integer id;

    @NotBlank(message = "Title is required")
    public String title;

    @NotBlank(message = "Content is required")
    public String content;

    public Integer userId;

    public String fileName;
    public String filePath;
    
}
