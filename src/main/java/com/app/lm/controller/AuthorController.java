package com.app.lm.controller;

import com.app.lm.dto.AuthorReqDto;
import com.app.lm.model.Book;
import com.app.lm.model.Author;
import com.app.lm.service.AuthorService;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/authors")
public class AuthorController {

    private final AuthorService authorService;

    public AuthorController(AuthorService authorService) {
        this.authorService = authorService;
    }

    @PostMapping
    public Author addAuthor(@RequestBody AuthorReqDto dto) {
        return authorService.addAuthor(dto);
    }

    @PostMapping("/{authorId}/book")
    public Book addBook(@PathVariable int authorId,
                        @RequestBody Book book) {
        return authorService.addBook(authorId, book);
    }
}
