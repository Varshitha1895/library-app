package com.library.repository;

import com.library.entity.Author;
import com.library.entity.Book;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.orm.jpa.DataJpaTest;
import org.springframework.test.context.ActiveProfiles;

import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;

@DataJpaTest
public class BookRepositoryTest {

    @Autowired
    private BookRepository bookRepository;

    @Autowired
    private AuthorRepository authorRepository;

    private Author testAuthor;

    @BeforeEach
    void setUp() {
        testAuthor = authorRepository.save(
            new Author(null, "Test Author", "Indian", "test@repo.com", 1990, null)
        );
        bookRepository.save(new Book(null, "Test Book One", "Fiction", 2020, "978-0000000001", testAuthor));
        bookRepository.save(new Book(null, "Test Book Two", "Drama",   2021, "978-0000000002", testAuthor));
    }

    @Test
    void testFindAllBooksWithAuthors_ReturnsAllBooks() {
        List<Book> books = bookRepository.findAllBooksWithAuthors();
        assertFalse(books.isEmpty());
        assertNotNull(books.get(0).getAuthor());
    }

    @Test
    void testFindBooksByAuthorId_ReturnsCorrectBooks() {
        List<Book> books = bookRepository.findBooksByAuthorId(testAuthor.getId());
        assertEquals(2, books.size());
        assertTrue(books.stream().allMatch(b -> b.getAuthor().getId().equals(testAuthor.getId())));
    }

    @Test
    void testSearchByTitle_ReturnsMatchingBooks() {
        List<Book> results = bookRepository.searchByTitle("Test");
        assertEquals(2, results.size());
    }

    @Test
    void testFindByGenre_ReturnsCorrectBooks() {
        List<Book> results = bookRepository.findByGenre("Fiction");
        assertEquals(1, results.size());
        assertEquals("Test Book One", results.get(0).getTitle());
    }

    @Test
    void testSaveAndFindById() {
        Book newBook = new Book(null, "New Book", "Sci-Fi", 2022, "978-0000000003", testAuthor);
        Book saved = bookRepository.save(newBook);
        assertNotNull(saved.getId());

        Optional<Book> found = bookRepository.findById(saved.getId());
        assertTrue(found.isPresent());
        assertEquals("New Book", found.get().getTitle());
    }

    @Test
    void testFindBooksWithAuthorNames_ReturnsJoinedData() {
        List<Object[]> results = bookRepository.findBooksWithAuthorNames();
        assertFalse(results.isEmpty());
        Object[] row = results.get(0);
        assertNotNull(row[0]); // title
        assertNotNull(row[3]); // author name
    }
}
