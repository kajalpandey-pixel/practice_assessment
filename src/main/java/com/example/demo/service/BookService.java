package com.example.demo.service;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.UUID;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.stream.Collectors;

import org.springframework.stereotype.Service;

import com.example.demo.model.Book;
import com.example.demo.model.BookStatus;

import jakarta.annotation.PreDestroy;

@Service 
public class BookService {
   private final ExecutorService executor = Executors.newFixedThreadPool(2);
   private final Map<String, Book> books = new ConcurrentHashMap<>();



   
    public Book createBook(String title) {
        String id = UUID.randomUUID().toString();

        Book book = new Book(title, BookStatus.Processing);
        book.setId(id);
        books.put(id, book);

        // Background task: after 3 seconds, mark AVAILABLE
        executor.submit(() -> {
            try {
                Thread.sleep(3000);

                Book b = books.get(id);
                if (b != null) {
                    b.setStatus(BookStatus.Available);
                    // no need to put again because object reference is the same
                }
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt(); // good practice
            }
        });

        return book;
    }
     public Map<String, Long> getBookAudit() {
    return books.values().stream()
            .collect(Collectors.groupingBy(
                    book -> book.getStatus().name(), // key
                    Collectors.counting()              // value
            ));
}
    public List<Book> getAllBooks() {
        return new ArrayList<>(books.values());
    }

    public Book getBookById(String id) {
        return books.get(id);
    }

    @PreDestroy
    public void shutdown() {
        executor.shutdown();
    }
}
