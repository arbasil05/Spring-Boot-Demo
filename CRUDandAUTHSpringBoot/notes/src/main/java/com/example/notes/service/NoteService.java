package com.example.notes.service;

import com.example.notes.model.Note;
import com.example.notes.model.User;
import com.example.notes.repository.NoteRepository;
import com.example.notes.repository.UserRepository;
import org.springframework.core.io.Resource;
import org.springframework.core.io.UrlResource;
import org.springframework.http.HttpHeaders;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import java.io.File;
import java.io.IOException;
import java.net.MalformedURLException;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.List;
import java.util.UUID;

@Service
public class NoteService {

    private final NoteRepository noteRepository;
    private final UserRepository userRepository;

    public NoteService(NoteRepository noteRepository, UserRepository userRepository) {
        this.noteRepository = noteRepository;
        this.userRepository = userRepository;
    }

    public Note add(String title, String content, MultipartFile file, String username) {

        User user = userRepository.findByUsername(username)
                .orElseThrow(() -> new RuntimeException("User not found"));

        Note note = new Note();
        note.title = title;
        note.content = content;
        note.userId = user.id;

        // 📦 File handling
        if (file != null && !file.isEmpty()) {
            try {
                String uploadDir = System.getProperty("user.dir") + "/uploads/";

                File dir = new File(uploadDir);
                if (!dir.exists()) {
                    boolean created = dir.mkdirs();
                    if (!created) {
                        throw new RuntimeException("Could not create upload directory");
                    }
                }

                String originalName = file.getOriginalFilename();
                if (originalName == null) {
                    throw new RuntimeException("Invalid file name");
                }

                String uniqueFileName = UUID.randomUUID() + "_" + originalName;

                File destination = new File(uploadDir + uniqueFileName);

                // DEBUG (optional)
                System.out.println("Saving file to: " + destination.getAbsolutePath());

                file.transferTo(destination);

                note.fileName = originalName;
                note.filePath = destination.getAbsolutePath();

            } catch (IOException e) {
                throw new RuntimeException("File upload failed");
            }
        }

        return noteRepository.save(note);
    }

    public List<Note> getNotes(String username) {
        User user = userRepository.findByUsername(username)
                .orElseThrow(() -> new RuntimeException("User not found"));
        return noteRepository.findNotesByUserId(user.id);
    }

    public String deleteNote(int id, String username) {
        User user = userRepository.findByUsername(username)
                .orElseThrow(() -> new RuntimeException("User not found"));

        Note note = noteRepository.findNoteById(id)
                .orElseThrow(() -> new RuntimeException("Note not found"));

        if (!note.userId.equals(user.id)) {
            throw new RuntimeException("Unauthorized");
        }

        noteRepository.deleteById(id);

        return "Note deleted";
    }

    public ResponseEntity<Resource> getFile(int id, String username) {

        User user = userRepository.findByUsername(username)
                .orElseThrow(() -> new RuntimeException("User not found"));

        Note note = noteRepository.findNoteById(id)
                .orElseThrow(() -> new RuntimeException("Note not found"));

        // 🔐 SECURITY CHECK
        if (!note.userId.equals(user.id)) {
            throw new RuntimeException("Unauthorized");
        }

        if (note.filePath == null) {
            throw new RuntimeException("No file attached");
        }

        try {
            Path path = Paths.get(note.filePath);
            Resource resource = new UrlResource(path.toUri());

            if (!resource.exists()) {
                throw new RuntimeException("File not found");
            }

            return ResponseEntity.ok()
                    .header(HttpHeaders.CONTENT_DISPOSITION,
                            "attachment; filename=\"" + note.fileName + "\"")
                    .body(resource);

        } catch (MalformedURLException e) {
            throw new RuntimeException("Error loading file");
        }
    }
}