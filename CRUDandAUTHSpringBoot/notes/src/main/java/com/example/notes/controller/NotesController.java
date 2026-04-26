package com.example.notes.controller;

import com.example.notes.model.Note;
import com.example.notes.service.NoteService;
import org.springframework.core.io.Resource;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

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
    public Note createNote(@RequestParam String title,
                           @RequestParam String content,
                           @RequestParam(required = false) MultipartFile file,
                           Principal principal){
        return noteService.add(title,content,file,principal.getName());
    }

    @GetMapping("/all")
    public List<Note> getNotes(Principal principal){
        return noteService.getNotes(principal.getName());
    }

    @DeleteMapping("/delete/{id}")
    public String deleteNote(@PathVariable int id, Principal principal){
        return noteService.deleteNote(id,principal.getName());
    }

    @GetMapping("/file/{id}")
    public ResponseEntity<Resource> getFile(@PathVariable int id, Principal principal) {
        return noteService.getFile(id, principal.getName());
    }



}
