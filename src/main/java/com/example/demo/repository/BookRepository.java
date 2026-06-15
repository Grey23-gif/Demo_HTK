package com.example.demo.repository;

import com.example.demo.entity.Book;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;

public interface BookRepository extends JpaRepository<Book, Long> {
    Page<Book> findByIsDeletedFalse (Pageable pageable);

    Page<Book> findByTitleContainingIgnoreCaseAndIsDeletedFalse(String title, Pageable pageable);

    Page<Book> findByAuthorContainingIgnoreCaseAndIsDeletedFalse(String author, Pageable pageable);

    Page<Book> findByTitleContainingIgnoreCaseOrAuthorContainingIgnoreCaseAndIsDeletedFalse(String title, String author, Pageable pageable);
}
