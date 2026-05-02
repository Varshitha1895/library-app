package com.example.library.service;

import com.example.library.entity.Author;
import com.example.library.entity.Book;

import java.util.List;

public interface LibraryService {
    List<Book> getAllBooksWithAuthors();
    List<Author> getAllAuthors();
    Book getBookById(Long id);
    Book saveBook(Book book);
    void deleteBook(Long id);
}
