package com.example.demo.controller;

import com.example.demo.dto.BookPatchRequest;
import com.example.demo.dto.BookRequest;
import com.example.demo.response.BookResponse;
import com.example.demo.service.BookService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/v1/books")
@RequiredArgsConstructor
public class BookController {
    private final BookService bookService;

    @PostMapping
    public BookResponse createBook(@Valid @RequestBody BookRequest request) {
        return bookService.createBook(request);
    }

    @GetMapping
    public Page<BookResponse> getAllBooks(
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "5") int size
    ) {
        return bookService.getAllBooks(page, size);
    }

    @PostMapping("/{id}")
    public BookResponse updateBook(
            @PathVariable Long id,
            @Valid @RequestBody BookRequest request
    ) {
        return bookService.updateBook(id, request);
    }

    @PatchMapping("/{id}")
    public BookResponse patchBook(
            @PathVariable Long id,
            @Valid @RequestBody BookPatchRequest request
    ) {
        return bookService.patchBook(id, request);
    }

    @DeleteMapping("/{id}")
    public String deleteBook(@PathVariable long id) {
        bookService.deletedBook(id);

        return "Xóa sách thành công";
    }

    @GetMapping("/search")
    public Page<BookResponse> searchBook(
            @RequestParam(required = false) String title,
            @RequestParam(required = false) String author,
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "5") int size
    ) {
        return bookService.searchBook(title, author, page, size);
    }
}
