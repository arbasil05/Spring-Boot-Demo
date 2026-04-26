package com.example.notes.repository;

import com.example.notes.model.Note;
import org.springframework.data.repository.CrudRepository;

import java.util.List;
import java.util.Optional;


public interface NoteRepository extends CrudRepository<Note,Integer> {

    List<Note> findNotesByUserId(int userId);
    Optional<Note> findNoteById(int id);

}
