package com.library.service;

import com.library.entity.Author;
import com.library.repository.AuthorRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@Transactional
public class AuthorService {

    @Autowired
    private AuthorRepository authorRepository;

    // Get all authors
    public List<Author> getAllAuthors() {
        return authorRepository.findAll();
    }

    // Get author by ID
    public Author getAuthorById(Long id) {
        return authorRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Author not found with id: " + id));
    }

    // Save new author
    public Author saveAuthor(Author author) {
        // Check if email already exists
        if (author.getEmail() != null && !author.getEmail().isEmpty()) {
            if (authorRepository.findByEmail(author.getEmail()).isPresent()) {
                throw new RuntimeException("Author with email " + author.getEmail() + " already exists!");
            }
        }
        return authorRepository.save(author);
    }

    // Update existing author
    public Author updateAuthor(Long id, Author updatedAuthor) {
        Author existing = getAuthorById(id);
        existing.setName(updatedAuthor.getName());
        existing.setNationality(updatedAuthor.getNationality());
        existing.setEmail(updatedAuthor.getEmail());
        existing.setBirthYear(updatedAuthor.getBirthYear());
        return authorRepository.save(existing);
    }

    // Get authors who have books (uses INNER JOIN query)
    public List<Author> getAuthorsWithBooks() {
        return authorRepository.findAuthorsWithBooks();
    }

    // Search authors by name
    public List<Author> searchByName(String keyword) {
        return authorRepository.searchByName(keyword);
    }
}
