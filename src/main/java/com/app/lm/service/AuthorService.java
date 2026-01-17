package com.app.lm.service;

import com.app.lm.dto.AuthorReqDto;
import com.app.lm.model.Author;
import com.app.lm.model.Book;

public interface AuthorService {

    Author addAuthor(AuthorReqDto dto);
    Book addBook(int authorId, Book book);
}
