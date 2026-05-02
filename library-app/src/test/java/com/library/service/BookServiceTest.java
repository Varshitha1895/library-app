package com.library.service;

import com.library.entity.Author;
import com.library.entity.Book;
import com.library.repository.AuthorRepository;
import com.library.repository.BookRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.Arrays;
import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
public class BookServiceTest {

    @Mock
    private BookRepository bookRepository;

    @Mock
    private AuthorRepository authorRepository;

    @InjectMocks
    private BookService bookService;

    private Author sampleAuthor;
    private Book sampleBook;

    @BeforeEach
    void setUp() {
        sampleAuthor = new Author(1L, "J.K. Rowling", "British", "jk@test.com", 1965, null);
        sampleBook   = new Book(1L, "Harry Potter", "Fantasy", 1997, "978-0439708180", sampleAuthor);
    }

    // ---- getAllBooks ----
    @Test
    void testGetAllBooks_ReturnsListOfBooks() {
        when(bookRepository.findAllBooksWithAuthors()).thenReturn(Arrays.asList(sampleBook));
        List<Book> result = bookService.getAllBooks();
        assertEquals(1, result.size());
        assertEquals("Harry Potter", result.get(0).getTitle());
        verify(bookRepository, times(1)).findAllBooksWithAuthors();
    }

    @Test
    void testGetAllBooks_ReturnsEmptyWhenNoBooks() {
        when(bookRepository.findAllBooksWithAuthors()).thenReturn(Arrays.asList());
        List<Book> result = bookService.getAllBooks();
        assertTrue(result.isEmpty());
    }

    // ---- getBookById ----
    @Test
    void testGetBookById_ReturnsBook() {
        when(bookRepository.findById(1L)).thenReturn(Optional.of(sampleBook));
        Book result = bookService.getBookById(1L);
        assertNotNull(result);
        assertEquals("Harry Potter", result.getTitle());
    }

    @Test
    void testGetBookById_ThrowsExceptionWhenNotFound() {
        when(bookRepository.findById(99L)).thenReturn(Optional.empty());
        RuntimeException ex = assertThrows(RuntimeException.class, () -> bookService.getBookById(99L));
        assertTrue(ex.getMessage().contains("not found"));
    }

    // ---- saveBook ----
    @Test
    void testSaveBook_SavesSuccessfully() {
        when(authorRepository.findById(1L)).thenReturn(Optional.of(sampleAuthor));
        when(bookRepository.save(any(Book.class))).thenReturn(sampleBook);

        Book result = bookService.saveBook(sampleBook);
        assertNotNull(result);
        assertEquals("Harry Potter", result.getTitle());
        verify(bookRepository, times(1)).save(any(Book.class));
    }

    @Test
    void testSaveBook_ThrowsWhenAuthorNotFound() {
        when(authorRepository.findById(1L)).thenReturn(Optional.empty());
        assertThrows(RuntimeException.class, () -> bookService.saveBook(sampleBook));
    }

    // ---- updateBook ----
    @Test
    void testUpdateBook_UpdatesFields() {
        Book updated = new Book(null, "Harry Potter 2", "Fantasy", 1998, "978-0000000001", sampleAuthor);
        when(bookRepository.findById(1L)).thenReturn(Optional.of(sampleBook));
        when(authorRepository.findById(1L)).thenReturn(Optional.of(sampleAuthor));
        when(bookRepository.save(any(Book.class))).thenReturn(sampleBook);

        Book result = bookService.updateBook(1L, updated);
        verify(bookRepository, times(1)).save(any(Book.class));
    }

    // ---- getBooksByAuthor ----
    @Test
    void testGetBooksByAuthor_ReturnsBookList() {
        when(bookRepository.findBooksByAuthorId(1L)).thenReturn(Arrays.asList(sampleBook));
        List<Book> result = bookService.getBooksByAuthor(1L);
        assertEquals(1, result.size());
    }
}
