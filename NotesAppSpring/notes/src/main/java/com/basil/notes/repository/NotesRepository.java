package com.basil.notes.repository;

import java.util.List;

import org.springframework.data.repository.CrudRepository;
import com.basil.notes.model.Note;

public interface NotesRepository extends CrudRepository<Note, Integer> {

    List<Note> findByTitleContainingIgnoreCase(String title);
}
