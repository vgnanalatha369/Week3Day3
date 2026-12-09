package com.example.librarymanagement.service;

import com.example.librarymanagement.exception.*;
import com.example.librarymanagement.model.Book;
import com.example.librarymanagement.repository.BookRepository;
import com.example.librarymanagement.util.RequestUtil;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.*;

@Service
public class BookService {

    private final BookRepository repository;

    public BookService(BookRepository repository) {
        this.repository = repository;
    }

    public Book create(Book entity) {
        entity.setBookId(null);
        return repository.save(entity);
    }

    public List<Book> getAll() {
        return repository.findAll();
    }

    public Book getById(Long id) {
        return repository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Book not found with id: " + id));
    }

    public Book update(Long id, Book entity) {
        Book existing = getById(id);
        existing.setBookName(entity.getBookName());
        existing.setAuthor(entity.getAuthor());
        existing.setPublisher(entity.getPublisher());
        existing.setCategory(entity.getCategory());
        existing.setPrice(entity.getPrice());
        existing.setAvailableCopies(entity.getAvailableCopies());
        return repository.save(existing);
    }

    public void delete(Long id) {
        Book existing = getById(id);
        repository.delete(existing);
    }

    public List<Book> getByAuthorIgnoreCase(String author) {
        return repository.findByAuthorIgnoreCase(author);
    }

    public List<Book> getByCategoryIgnoreCase(String category) {
        return repository.findByCategoryIgnoreCase(category);
    }

    public List<Book> getByAvailableCopiesGreaterThan(Integer above) {
        return repository.findByAvailableCopiesGreaterThan(above);
    }

    public Book issueBook(Long id) {
        Book book = getById(id);
        if (book.getAvailableCopies() <= 0) {
            throw new BadRequestException("No copies available to issue for book id: " + id);
        }
        book.setAvailableCopies(book.getAvailableCopies() - 1);
        return repository.save(book);
    }

    public Book returnBook(Long id) {
        Book book = getById(id);
        book.setAvailableCopies(book.getAvailableCopies() + 1);
        return repository.save(book);
    }
}
