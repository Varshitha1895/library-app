package com.library.repository;

import com.library.entity.Author;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface AuthorRepository extends JpaRepository<Author, Long> {

    // Custom query - find by email
    Optional<Author> findByEmail(String email);

    // Custom query - find authors by nationality
    List<Author> findByNationality(String nationality);

    // Custom JPQL query - find authors who have books (INNER JOIN)
    @Query("SELECT DISTINCT a FROM Author a INNER JOIN a.books b")
    List<Author> findAuthorsWithBooks();

    // Custom query - search by name containing keyword
    @Query("SELECT a FROM Author a WHERE LOWER(a.name) LIKE LOWER(CONCAT('%', :keyword, '%'))")
    List<Author> searchByName(@org.springframework.data.repository.query.Param("keyword") String keyword);
}
