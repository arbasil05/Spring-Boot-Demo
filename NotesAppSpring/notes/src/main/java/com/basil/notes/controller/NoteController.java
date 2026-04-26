package com.basil.notes.controller;

import java.util.*;

import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.basil.notes.model.Note;
import com.basil.notes.service.NoteService;

@RestController
@RequestMapping("/notes")
@CrossOrigin(origins = "*")
public class NoteController {

    private final NoteService service;

    public NoteController(NoteService service) {
        this.service = service;
    }

    @PostMapping
    public Note create(@RequestBody @jakarta.validation.Valid Note note) {
        return service.create(note);
    }

    @GetMapping
    public Iterable<Note> getAll() {
        return service.getAll();
    }

    @PutMapping("/{id}")
    public Note update(@PathVariable Integer id, @RequestBody @jakarta.validation.Valid Note note) {
        return service.update(id, note);
    }

    @DeleteMapping("/{id}")
    public String delete(@PathVariable Integer id) {
        return service.delete(id);
    }

    @GetMapping("/search")
    public List<Note> search(@RequestParam String title) {
        return service.search(title);
    }

}
