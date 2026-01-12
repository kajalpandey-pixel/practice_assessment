package com.example.demo.controller;

import com.example.demo.model.Book;
import com.example.demo.service.BookService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/books")
public class BookController {

    private final BookService service;

    public BookController(BookService service) {
        this.service = service;
    }

    public static class CreateBookRequest {
        public String title;
    }

    // POST /books => return 202 Accepted immediately  
    
    
        
        @PostMapping("/addbook")
        public ResponseEntity<Book> create(@RequestBody CreateBookRequest req) {
        Book created = service.createBook(req.title);
        return ResponseEntity.accepted().body(created); // 202
    }

    // GET /books => see status change from PROCESSING -> AVAILABLE after ~3s
    @GetMapping
    public List<Book> getAll() {
        return service.getAllBooks();
    }

    // Optional: GET /books/{id} (nice for checking one book)
    @GetMapping("/{id}")
    public ResponseEntity<Book> getById(@PathVariable String id) {
        Book b = service.getBookById(id);
        return (b == null) ? ResponseEntity.notFound().build() : ResponseEntity.ok(b);
    }
}
