package com.app.lm.service;

import com.app.lm.dto.AuthorReqDto;
import com.app.lm.model.Author;
import com.app.lm.model.Book;
import com.app.lm.repository.AuthorRepository;
import com.app.lm.repository.BookRepository;
import org.springframework.stereotype.Service;

@Service
public class AuthorServiceImpl implements AuthorService {

    private final AuthorRepository authorRepository;
    private final BookRepository bookRepository;

    public AuthorServiceImpl(AuthorRepository authorRepository,
                             BookRepository bookRepository) {
        this.authorRepository = authorRepository;
        this.bookRepository = bookRepository;
    }

    @Override
    public Author addAuthor(AuthorReqDto dto) {

        Author author = new Author();
        author.setName(dto.getName());
        author.setEmail(dto.getEmail());

        return authorRepository.save(author);
    }

    @Override
    public Book addBook(int authorId, Book book) {

        Author author = authorRepository.findById(authorId)
                .orElseThrow(() -> new RuntimeException("Author not found"));

        book.setAuthor(author);
        return bookRepository.save(book);
    }
}
