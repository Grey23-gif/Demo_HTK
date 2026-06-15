package com.example.demo.service;

import com.example.demo.dto.BookPatchRequest;
import com.example.demo.dto.BookRequest;
import com.example.demo.response.BookResponse;
import org.springframework.data.domain.Page;

public interface BookService {
    BookResponse createBook(BookRequest request);

    Page<BookResponse> getAllBooks(int page, int size);

    BookResponse updateBook(Long id, BookRequest request);

    BookResponse patchBook(Long id, BookPatchRequest request);

    void deletedBook(Long id);

    Page<BookResponse> searchBook(String title, String author, int page, int size);
}
