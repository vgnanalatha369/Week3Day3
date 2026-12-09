package com.example.librarymanagement.repository;

import com.example.librarymanagement.model.Book;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface BookRepository extends JpaRepository<Book, Long> {

    List<Book> findByAuthorIgnoreCase(String author);

    List<Book> findByCategoryIgnoreCase(String category);

    List<Book> findByAvailableCopiesGreaterThan(Integer above);
}
