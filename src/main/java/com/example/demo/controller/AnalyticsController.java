package com.example.demo.controller;

import java.util.Map;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.demo.service.BookService;

@RestController
@RequestMapping("/analytics")
public class AnalyticsController {

    private final BookService bookService;

    public AnalyticsController(BookService bookService) {
        this.bookService = bookService;
    }

    @GetMapping("/audit")
    public Map<String, Long> audit() {
        return bookService.getBookAudit();
    }
}
