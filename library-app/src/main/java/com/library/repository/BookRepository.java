package com.library.repository;

import com.library.entity.Book;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface BookRepository extends JpaRepository<Book, Long> {

    // Custom query - INNER JOIN books with authors (required by assignment)
    @Query("SELECT b FROM Book b INNER JOIN b.author a")
    List<Book> findAllBooksWithAuthors();

    // Custom query - find books by specific author id (INNER JOIN)
    @Query("SELECT b FROM Book b INNER JOIN b.author a WHERE a.id = :authorId")
    List<Book> findBooksByAuthorId(@Param("authorId") Long authorId);

    // Custom query - find books by genre
    List<Book> findByGenre(String genre);

    // Custom query - search books by title keyword
    @Query("SELECT b FROM Book b WHERE LOWER(b.title) LIKE LOWER(CONCAT('%', :keyword, '%'))")
    List<Book> searchByTitle(@Param("keyword") String keyword);

    // Custom query - join books and authors, return book+author name
    @Query("SELECT b.title, b.genre, b.publishedYear, a.name FROM Book b INNER JOIN b.author a ORDER BY a.name")
    List<Object[]> findBooksWithAuthorNames();
}
