package com.example.notes.controller;

import com.example.notes.model.Note;
import com.example.notes.service.NoteService;
import org.springframework.data.relational.core.sql.Not;
import org.springframework.web.bind.annotation.*;

import java.security.Principal;
import java.util.List;

@RestController
@RequestMapping("/note")
public class NotesController {

    private final NoteService noteService;

    public NotesController(NoteService noteService){
        this.noteService = noteService;
    }

    @PostMapping("/create")
    public Note createNote(@RequestBody Note note, Principal principal){
        return noteService.add(note,principal.getName());
    }

    @GetMapping("/all")
    public List<Note> getNotes(Principal principal){
        return noteService.getNotes(principal.getName());
    }

    @DeleteMapping("/delete/{id}")
    public String deleteNote(@PathVariable int id, Principal principal){
        return noteService.deleteNote(id,principal.getName());
    }



}
