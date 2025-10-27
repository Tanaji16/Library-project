package com.readradar.library_api.controller;

import com.readradar.library_api.model.Book;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/api/books")
@CrossOrigin(origins = "http://127.0.0.1:5500") 
public class BookController {

    @GetMapping
    public List<Book> getAllBooks() {
        return List.of(
            new Book(1L, "The Martian", "Andy Weir", 50, 100),
            new Book(2L, "Educated", "Tara Westover", 50, 100),
            new Book(3L, "Atomic Habits", "James Clear", 50, 100),
            new Book(4L, "Project Hail Mary", "Andy Weir", 50, 100),
            new Book(5L, "The Great Gatsby", "F. Scott Fitzgerald", 50, 100),
            new Book(6L, "Sapiens", "Yuval Noah Harari", 50, 100)
        );
    }
}