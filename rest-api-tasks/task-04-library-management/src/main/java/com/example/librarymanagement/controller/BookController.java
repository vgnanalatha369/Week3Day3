package com.example.librarymanagement.controller;

import com.example.librarymanagement.model.Book;
import com.example.librarymanagement.service.BookService;
import com.example.librarymanagement.util.RequestUtil;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.*;

@RestController
@RequestMapping("/api/books")
public class BookController {

    private final BookService service;

    public BookController(BookService service) {
        this.service = service;
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public Book create(@Valid @RequestBody Book entity) {
        return service.create(entity);
    }

    @GetMapping
    public List<Book> getAll() {
        return service.getAll();
    }

    @GetMapping("/{id}")
    public Book getById(@PathVariable Long id) {
        return service.getById(id);
    }

    @PutMapping("/{id}")
    public Book update(@PathVariable Long id, @Valid @RequestBody Book entity) {
        return service.update(id, entity);
    }

    @DeleteMapping("/{id}")
    public Map<String, String> delete(@PathVariable Long id) {
        service.delete(id);
        return Map.of("message", "Book deleted successfully with id: " + id);
    }

    @GetMapping("/author/{author}")
    public List<Book> getByAuthorIgnoreCase(@PathVariable String author) {
        return service.getByAuthorIgnoreCase(author);
    }

    @GetMapping("/category/{category}")
    public List<Book> getByCategoryIgnoreCase(@PathVariable String category) {
        return service.getByCategoryIgnoreCase(category);
    }

    @GetMapping("/available")
    public List<Book> getByAvailableCopiesGreaterThan(@RequestParam(defaultValue = "0") Integer above) {
        return service.getByAvailableCopiesGreaterThan(above);
    }

    @PutMapping("/{id}/issue")
    public Book issueBook(@PathVariable Long id) {
        return service.issueBook(id);
    }

    @PutMapping("/{id}/return")
    public Book returnBook(@PathVariable Long id) {
        return service.returnBook(id);
    }
}
