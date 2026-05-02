package com.library.service;

import com.library.entity.Author;
import com.library.repository.AuthorRepository;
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
public class AuthorServiceTest {

    @Mock
    private AuthorRepository authorRepository;

    @InjectMocks
    private AuthorService authorService;

    private Author sampleAuthor;

    @BeforeEach
    void setUp() {
        sampleAuthor = new Author(1L, "George Orwell", "British", "orwell@test.com", 1903, null);
    }

    // ---- getAllAuthors ----
    @Test
    void testGetAllAuthors_ReturnsList() {
        when(authorRepository.findAll()).thenReturn(Arrays.asList(sampleAuthor));
        List<Author> result = authorService.getAllAuthors();
        assertEquals(1, result.size());
        assertEquals("George Orwell", result.get(0).getName());
    }

    // ---- getAuthorById ----
    @Test
    void testGetAuthorById_ReturnsAuthor() {
        when(authorRepository.findById(1L)).thenReturn(Optional.of(sampleAuthor));
        Author result = authorService.getAuthorById(1L);
        assertNotNull(result);
        assertEquals("George Orwell", result.getName());
    }

    @Test
    void testGetAuthorById_ThrowsWhenNotFound() {
        when(authorRepository.findById(99L)).thenReturn(Optional.empty());
        assertThrows(RuntimeException.class, () -> authorService.getAuthorById(99L));
    }

    // ---- saveAuthor ----
    @Test
    void testSaveAuthor_SavesSuccessfully() {
        when(authorRepository.findByEmail(anyString())).thenReturn(Optional.empty());
        when(authorRepository.save(any(Author.class))).thenReturn(sampleAuthor);

        Author result = authorService.saveAuthor(sampleAuthor);
        assertNotNull(result);
        verify(authorRepository, times(1)).save(sampleAuthor);
    }

    @Test
    void testSaveAuthor_ThrowsWhenEmailExists() {
        when(authorRepository.findByEmail("orwell@test.com")).thenReturn(Optional.of(sampleAuthor));
        assertThrows(RuntimeException.class, () -> authorService.saveAuthor(sampleAuthor));
    }

    // ---- updateAuthor ----
    @Test
    void testUpdateAuthor_UpdatesFields() {
        Author updated = new Author(null, "Eric Blair", "British", "eric@test.com", 1903, null);
        when(authorRepository.findById(1L)).thenReturn(Optional.of(sampleAuthor));
        when(authorRepository.save(any(Author.class))).thenReturn(sampleAuthor);

        authorService.updateAuthor(1L, updated);
        verify(authorRepository, times(1)).save(any(Author.class));
    }

    // ---- getAuthorsWithBooks ----
    @Test
    void testGetAuthorsWithBooks_ReturnsList() {
        when(authorRepository.findAuthorsWithBooks()).thenReturn(Arrays.asList(sampleAuthor));
        List<Author> result = authorService.getAuthorsWithBooks();
        assertEquals(1, result.size());
    }
}
