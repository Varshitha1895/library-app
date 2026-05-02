package com.library.seeder;

import com.library.entity.Author;
import com.library.entity.Book;
import com.library.repository.AuthorRepository;
import com.library.repository.BookRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import java.util.Arrays;
import java.util.List;

@Component
public class DataSeeder implements CommandLineRunner {

    @Autowired
    private AuthorRepository authorRepository;

    @Autowired
    private BookRepository bookRepository;

    @Override
    public void run(String... args) throws Exception {
        // Only seed if database is empty
        if (authorRepository.count() == 0) {
            System.out.println(">>> Seeding database with sample data...");

            // Create 10 Authors
            Author a1 = new Author(null, "J.K. Rowling", "British", "jk@library.com", 1965, null);
            Author a2 = new Author(null, "George Orwell", "British", "orwell@library.com", 1903, null);
            Author a3 = new Author(null, "Haruki Murakami", "Japanese", "murakami@library.com", 1949, null);
            Author a4 = new Author(null, "Gabriel Garcia Marquez", "Colombian", "gabriel@library.com", 1927, null);
            Author a5 = new Author(null, "Toni Morrison", "American", "toni@library.com", 1931, null);
            Author a6 = new Author(null, "Leo Tolstoy", "Russian", "tolstoy@library.com", 1828, null);
            Author a7 = new Author(null, "Franz Kafka", "Czech", "kafka@library.com", 1883, null);
            Author a8 = new Author(null, "Virginia Woolf", "British", "woolf@library.com", 1882, null);
            Author a9 = new Author(null, "Albert Camus", "French", "camus@library.com", 1913, null);
            Author a10 = new Author(null, "Fyodor Dostoevsky", "Russian", "dostoevsky@library.com", 1821, null);

            List<Author> authors = authorRepository.saveAll(
                Arrays.asList(a1, a2, a3, a4, a5, a6, a7, a8, a9, a10)
            );

            // Create 10 Books
            List<Book> books = Arrays.asList(
                new Book(null, "Harry Potter and the Philosopher's Stone", "Fantasy", 1997, "978-0439708180", authors.get(0)),
                new Book(null, "1984", "Dystopian Fiction", 1949, "978-0451524935", authors.get(1)),
                new Book(null, "Animal Farm", "Political Satire", 1945, "978-0451526342", authors.get(1)),
                new Book(null, "Norwegian Wood", "Romance", 1987, "978-0375704024", authors.get(2)),
                new Book(null, "Kafka on the Shore", "Magical Realism", 2002, "978-1400079278", authors.get(2)),
                new Book(null, "One Hundred Years of Solitude", "Magical Realism", 1967, "978-0060883287", authors.get(3)),
                new Book(null, "Beloved", "Historical Fiction", 1987, "978-1400033416", authors.get(4)),
                new Book(null, "War and Peace", "Historical Novel", 1869, "978-1400079988", authors.get(5)),
                new Book(null, "The Metamorphosis", "Absurdist Fiction", 1915, "978-0553213690", authors.get(6)),
                new Book(null, "Mrs Dalloway", "Modernist Fiction", 1925, "978-0156628709", authors.get(7))
            );

            bookRepository.saveAll(books);
            System.out.println(">>> Database seeded: 10 authors and 10 books inserted!");
        } else {
            System.out.println(">>> Database already has data. Skipping seed.");
        }
    }
}
