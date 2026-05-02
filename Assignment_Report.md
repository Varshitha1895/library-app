# Library Management System - Spring Boot Assignment Report

## 1. Entity Relationship Design

The application manages two entities: `Author` and `Book`.
- **Author**: Represents the creator of books. It has an `id` (Primary Key), `name`, and `bio`.
- **Book**: Represents a library book. It has an `id` (Primary Key), `title`, `isbn` (Unique), and `author`.

### Relationship
There is a **One-to-Many** relationship from `Author` to `Book`, meaning one author can write multiple books, but a book is written by exactly one author (in this simplified model).
- The `Book` entity is the owning side of the relationship, mapped with `@ManyToOne` and `@JoinColumn(name = "author_id")`.
- The `Author` entity has a bidirectional `@OneToMany(mappedBy = "author")` mapping.

---

## 2. Implementation Details for Each Operation

### 2.1. Populate Database
The database is populated using a Spring Boot `CommandLineRunner` defined in the main `LibraryApplication` class. It injects 5 `Author` records and 10 `Book` records upon application startup using H2 in-memory database.

**Code Snippet:**
```java
@Bean
public CommandLineRunner loadData(AuthorRepository authorRepository, BookRepository bookRepository) {
    return args -> {
        Author author1 = new Author("J.K. Rowling", "...");
        // ... more authors
        authorRepository.saveAll(Arrays.asList(author1, ...));

        Book book1 = new Book("Harry Potter", "978-0590353403", author1);
        // ... more books
        bookRepository.saveAll(Arrays.asList(book1, ...));
    };
}
```

### 2.2. Create Operation
Users can create new books by clicking "Add New Book" which loads `form.jsp`.
The Controller `saveBook()` method processes the POST request.

**Code Snippet (Controller):**
```java
@PostMapping
public String saveBook(@ModelAttribute("book") Book book, RedirectAttributes redirectAttributes) {
    try {
        libraryService.saveBook(book);
        redirectAttributes.addFlashAttribute("successMessage", "Book saved successfully!");
    } catch (Exception e) {
        redirectAttributes.addFlashAttribute("errorMessage", "Error saving book...");
        return "redirect:/books/new";
    }
    return "redirect:/books";
}
```
*(Screenshot Placeholder: Create Form)*

### 2.3. Read Operation
The application displays all books alongside their respective authors. To avoid N+1 select issues, a custom JPQL query performs an inner join fetch.

**Custom Query (Repository):**
```java
@Query("SELECT b FROM Book b JOIN FETCH b.author")
List<Book> findAllBooksWithAuthors();
```

**Code Snippet (JSP View):**
```jsp
<c:forEach var="book" items="${books}">
    <tr>
        <td>${book.id}</td>
        <td>${book.title}</td>
        <td>${book.isbn}</td>
        <td>${book.author.name}</td>
        ...
```
*(Screenshot Placeholder: Books List View)*

### 2.4. Update Operation
The list view provides an "Edit" button for each book, navigating to `form.jsp` pre-filled with the book's details.

**Code Snippet (Controller Update):**
```java
@PostMapping("/update/{id}")
public String updateBook(@PathVariable("id") Long id, @ModelAttribute("book") Book book, RedirectAttributes redirectAttributes) {
    book.setId(id);
    libraryService.saveBook(book);
    return "redirect:/books";
}
```
*(Screenshot Placeholder: Edit Form)*

---

## 3. Challenges Faced and Solutions

1. **JSP Configuration with Spring Boot**: Modern Spring Boot favors Thymeleaf over JSP. To use JSPs, I had to ensure `tomcat-embed-jasper` and JSTL dependencies were correctly added to `pom.xml`, and the `application.properties` was configured with standard MVC view prefix (`/WEB-INF/jsp/`) and suffix (`.jsp`).
2. **N+1 Query Problem**: Simply querying all books resulted in multiple subsequent queries to fetch the associated author for each book.
   * **Solution**: Implemented a custom `@Query("SELECT b FROM Book b JOIN FETCH b.author")` in `BookRepository` to fetch books and their authors in a single inner join query, optimizing database reads.
3. **Handling Form Exceptions**: Dealing with unique constraint violations (like duplicate ISBNs) gracefully.
   * **Solution**: Wrapped the `saveBook` service call in a `try-catch` block within the controller. If an exception occurs (like `DataIntegrityViolationException`), it redirects back to the form and uses `RedirectAttributes.addFlashAttribute` to display a user-friendly error message.

---

## 4. Github URL

**Project URL**: `https://github.com/yourusername/library-app` *(Replace with actual URL before submission)*
