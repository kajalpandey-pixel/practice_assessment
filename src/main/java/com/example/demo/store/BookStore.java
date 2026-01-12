package com.example.demo.store;



import java.util.ArrayList ;
import java.util.Collections ;
import java.util.List ;

import org.springframework.stereotype.Component  ;

import com.example.demo.model.Book;
import com.example.demo.model.BookStatus ;


@Component 
public class BookStore {
     
    private final List<Book> books = new ArrayList<>() ; 
    
    public List<Book> getAllBooks() {
        return Collections.unmodifiableList(books) ;
    }  

    public Book addBook(String title) {
        Book newBook = new Book(title, BookStatus.Processing) ;
        books.add(newBook) ;
        return newBook ;
    }
    

}
