package com.example.demo.service.impl;

import com.example.demo.dto.BookPatchRequest;
import com.example.demo.dto.BookRequest;
import com.example.demo.entity.Book;
import com.example.demo.entity.BookStatus;
import com.example.demo.exception.ResourceNotFoundException;
import com.example.demo.repository.BookRepository;
import com.example.demo.response.BookResponse;
import com.example.demo.service.BookService;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class BookServiceImpl implements BookService {
    private final BookRepository bookRepository;

    @Override
    public BookResponse createBook(BookRequest request) {
        Book book = Book.builder()
                .title(request.getTitle())
                .author(request.getAuthor())
                .price(request.getPrice())
                .status(BookStatus.AVAILABLE)
                .isDeleted(false)
                .build();

        return toResponse(bookRepository.save(book));
    }

    @Override
    public Page<BookResponse> getAllBooks(int page, int size) {
        Pageable pageable = PageRequest.of(page, size);
        return bookRepository.findByIsDeletedFalse(pageable)
                .map(this::toResponse);
    }

    @Override
    public BookResponse updateBook(Long id, BookRequest request) {
        Book book = findBookById(id);

        book.setTitle(request.getTitle());
        book.setAuthor(request.getAuthor());
        book.setPrice(request.getPrice());

        return toResponse(bookRepository.save(book));
    }

    private Book findBookById(Long id) {
        return bookRepository.findById(id)
                .filter(book -> !book.getIsDeleted())
                .orElseThrow(() -> new ResourceNotFoundException("Không tìm thấy Book id = " + id));
    }

    @Override
    public BookResponse patchBook(Long id, BookPatchRequest request) {
        Book book = findBookById(id);

        if (request.getTitle() != null && !request.getTitle().isBlank()) {
            book.setTitle(request.getTitle());
        }

        if (request.getAuthor() != null && !request.getAuthor().isBlank()) {
            book.setAuthor(request.getAuthor());
        }

        if (request.getPrice() != null) {
            book.setPrice(request.getPrice());
        }

        return toResponse(bookRepository.save(book));
    }

    @Override
    public void deletedBook(Long id) {
        Book book = findBookById(id);

        book.setIsDeleted(true);
        bookRepository.save(book);
    }

    @Override
    public Page<BookResponse> searchBook(String title, String author, int page, int size) {
        Pageable pageable = PageRequest.of(page, size);

        if (title != null && author != null) {
            return bookRepository
                    .findByTitleContainingIgnoreCaseOrAuthorContainingIgnoreCaseAndIsDeletedFalse(
                            title,
                            author,
                            pageable
                    )
                    .map(this::toResponse);
        }

        if (title != null) {
            return bookRepository
                    .findByTitleContainingIgnoreCaseAndIsDeletedFalse(title, pageable)
                    .map(this::toResponse);
        }

        if (author != null) {
            return bookRepository
                    .findByAuthorContainingIgnoreCaseAndIsDeletedFalse(author, pageable)
                    .map(this::toResponse);
        }

        return getAllBooks(page, size);
    }

    private BookResponse toResponse(Book book) {
        return BookResponse.builder()
                .id(book.getId())
                .title(book.getTitle())
                .author(book.getAuthor())
                .price(book.getPrice())
                .status(book.getStatus())
                .build();
    }
}
