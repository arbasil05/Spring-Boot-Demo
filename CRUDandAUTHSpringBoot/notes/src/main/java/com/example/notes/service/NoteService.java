package com.example.notes.service;

import com.example.notes.model.Note;
import com.example.notes.model.User;
import com.example.notes.repository.NoteRepository;
import com.example.notes.repository.UserRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class NoteService {

    private final NoteRepository noteRepository;
    private final UserRepository userRepository;

    public NoteService(NoteRepository noteRepository,UserRepository userRepository){
        this.noteRepository = noteRepository;
        this.userRepository = userRepository;
    }

    public Note add(Note note,String username){
        User user = userRepository.findByUsername(username).orElseThrow(()->new RuntimeException("User not found"));
        note.userId = user.id;
        return noteRepository.save(note);
    }

    public List<Note> getNotes(String username){
        User user = userRepository.findByUsername(username).orElseThrow(()->new RuntimeException("User not found"));
        return noteRepository.findNotesByUserId(user.id);
    }

    public String deleteNote(int id,String username){
        User user = userRepository.findByUsername(username).orElseThrow(()->new RuntimeException("User not found"));

        Note note = noteRepository.findNoteById(id).orElseThrow(()->new RuntimeException("Note not found"));

        if(!note.userId.equals(user.id)){
            throw new RuntimeException("Unauthorized");
        }

        noteRepository.deleteById(id);

        return "Note deleted";
    }

}
