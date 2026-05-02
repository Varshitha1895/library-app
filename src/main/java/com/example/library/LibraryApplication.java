package com.example.library;

import com.example.library.entity.Author;
import com.example.library.entity.Book;
import com.example.library.repository.AuthorRepository;
import com.example.library.repository.BookRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;

import java.util.Arrays;

@SpringBootApplication
public class LibraryApplication {

    public static void main(String[] args) {
        SpringApplication.run(LibraryApplication.class, args);
    }

    @Bean
    public CommandLineRunner loadData(AuthorRepository authorRepository, BookRepository bookRepository) {
        return args -> {
            Author author1 = new Author("J.K. Rowling", "British author, best known for the Harry Potter series.");
            Author author2 = new Author("George R.R. Martin", "American novelist and short story writer.");
            Author author3 = new Author("J.R.R. Tolkien", "English writer, poet, philologist, and academic.");
            Author author4 = new Author("Agatha Christie", "English writer known for her 66 detective novels.");
            Author author5 = new Author("Stephen King", "American author of horror, supernatural fiction, suspense, crime, science-fiction, and fantasy novels.");

            authorRepository.saveAll(Arrays.asList(author1, author2, author3, author4, author5));

            Book book1 = new Book("Harry Potter and the Sorcerer's Stone", "978-0590353403", author1);
            Book book2 = new Book("Harry Potter and the Chamber of Secrets", "978-0439064866", author1);
            Book book3 = new Book("A Game of Thrones", "978-0553103540", author2);
            Book book4 = new Book("A Clash of Kings", "978-0553108033", author2);
            Book book5 = new Book("The Hobbit", "978-0547928227", author3);
            Book book6 = new Book("The Fellowship of the Ring", "978-0547928210", author3);
            Book book7 = new Book("And Then There Were None", "978-0312330873", author4);
            Book book8 = new Book("Murder on the Orient Express", "978-0007119318", author4);
            Book book9 = new Book("The Shining", "978-0307743657", author5);
            Book book10 = new Book("It", "978-1501142970", author5);

            bookRepository.saveAll(Arrays.asList(book1, book2, book3, book4, book5, book6, book7, book8, book9, book10));
            
            System.out.println("Database initialized with 10 books and 5 authors.");
        };
    }
}
