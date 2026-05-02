package com.example.library.repository;

import com.example.library.entity.Author;
import com.example.library.entity.Book;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.orm.jpa.DataJpaTest;
import org.springframework.boot.test.autoconfigure.orm.jpa.TestEntityManager;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

@DataJpaTest
public class BookRepositoryTest {

    @Autowired
    private TestEntityManager entityManager;

    @Autowired
    private BookRepository bookRepository;

    @Test
    public void testFindAllBooksWithAuthors() {
        Author author = new Author("Test Author", "Bio");
        entityManager.persist(author);

        Book book1 = new Book("Test Book 1", "ISBN-1", author);
        Book book2 = new Book("Test Book 2", "ISBN-2", author);
        entityManager.persist(book1);
        entityManager.persist(book2);
        entityManager.flush();

        List<Book> books = bookRepository.findAllBooksWithAuthors();

        assertNotNull(books);
        assertTrue(books.size() >= 2); 
        
        // Find our specific book to verify join
        Book foundBook = books.stream()
            .filter(b -> "Test Book 1".equals(b.getTitle()))
            .findFirst()
            .orElse(null);
            
        assertNotNull(foundBook);
        assertNotNull(foundBook.getAuthor());
        assertEquals("Test Author", foundBook.getAuthor().getName());
    }
}
