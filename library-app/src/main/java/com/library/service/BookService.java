package com.library.service;

import com.library.entity.Author;
import com.library.entity.Book;
import com.library.repository.AuthorRepository;
import com.library.repository.BookRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@Transactional
public class BookService {

    @Autowired
    private BookRepository bookRepository;

    @Autowired
    private AuthorRepository authorRepository;

    // Get all books using INNER JOIN with authors
    public List<Book> getAllBooks() {
        return bookRepository.findAllBooksWithAuthors();
    }

    // Get book by ID
    public Book getBookById(Long id) {
        return bookRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Book not found with id: " + id));
    }

    // Save new book
    public Book saveBook(Book book) {
        // Validate author exists
        if (book.getAuthor() == null || book.getAuthor().getId() == null) {
            throw new RuntimeException("Author is required for a book!");
        }
        Author author = authorRepository.findById(book.getAuthor().getId())
                .orElseThrow(() -> new RuntimeException("Author not found!"));
        book.setAuthor(author);
        return bookRepository.save(book);
    }

    // Update existing book
    public Book updateBook(Long id, Book updatedBook) {
        Book existing = getBookById(id);
        existing.setTitle(updatedBook.getTitle());
        existing.setGenre(updatedBook.getGenre());
        existing.setPublishedYear(updatedBook.getPublishedYear());
        existing.setIsbn(updatedBook.getIsbn());

        // Update author if changed
        if (updatedBook.getAuthor() != null && updatedBook.getAuthor().getId() != null) {
            Author author = authorRepository.findById(updatedBook.getAuthor().getId())
                    .orElseThrow(() -> new RuntimeException("Author not found!"));
            existing.setAuthor(author);
        }
        return bookRepository.save(existing);
    }

    // Get books by author ID (uses INNER JOIN query)
    public List<Book> getBooksByAuthor(Long authorId) {
        return bookRepository.findBooksByAuthorId(authorId);
    }

    // Get all books with author names via JOIN
    public List<Object[]> getBooksWithAuthorNames() {
        return bookRepository.findBooksWithAuthorNames();
    }

    // Search books by title
    public List<Book> searchByTitle(String keyword) {
        return bookRepository.searchByTitle(keyword);
    }
}
