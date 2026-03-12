package com.ensa.libraryservicebased.controller;

import com.ensa.libraryservicebased.model.Book;
import com.ensa.libraryservicebased.service.BookService;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/books")
public class BookController {

    private final BookService bookService;

    public BookController(BookService bookService) {
        this.bookService = bookService;
    }

    @GetMapping
    public List<Book> getAll() {
        return bookService.getBooks();
    }
}