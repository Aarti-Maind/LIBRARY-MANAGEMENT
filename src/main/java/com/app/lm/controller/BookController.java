package com.app.lm.controller;

import com.app.lm.model.Book;
import com.app.lm.repository.BookRepository;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/books")
public class BookController {

    private final BookRepository bookRepository;

    public BookController(BookRepository bookRepository) {
        this.bookRepository = bookRepository;
    }

    @GetMapping
    public List<Book> getAllBooks() {
        return bookRepository.findAll();
    }

    @GetMapping("/{id}")
    public Book getBook(@PathVariable int id) {
        return bookRepository.findById(id).orElseThrow();
    }

    @GetMapping("/available")
    public List<Book> availableBooks() {
        return bookRepository.findAll()
                .stream()
                .filter(Book::isAvailable)
                .toList();
    }
}
