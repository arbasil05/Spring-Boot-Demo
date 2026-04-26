package com.basil.notes.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.basil.notes.model.Note;
import com.basil.notes.repository.NotesRepository;

//this means spring will know this class contains buisness logics and detect it and manage automatically
@Service
public class NoteService {

    private final NotesRepository repo;

    public NoteService(NotesRepository repo) {
        this.repo = repo;
    }

    // POST
    public Note create(Note note) {
        return repo.save(note);
    }

    // GET
    public Iterable<Note> getAll() {
        return repo.findAll();
    }

    // PUT
    public Note update(Integer id, Note newNote) {
        Note note = repo.findById(id).orElseThrow(() -> new RuntimeException("Note not found"));

        note.title = newNote.title;
        note.content = newNote.content;

        return repo.save(note);
    }

    // DELETE
    public String delete(Integer id) {
        if (!repo.existsById(id)) {
            return "Note not found";
        }

        repo.deleteById(id);
        return "Deleted";
    }

    // SEARCH
    public List<Note> search(String title){
        return repo.findByTitleContainingIgnoreCase(title);
    }

}
