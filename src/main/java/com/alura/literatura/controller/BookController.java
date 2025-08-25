package com.alura.literatura.controller;

import com.alura.literatura.domain.book.BookService;
import com.alura.literatura.domain.book.dto.BookDTO;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
public class BookController {

    private final BookService service;

    public BookController(BookService service) {
        this.service = service;
    }

    @GetMapping("/books/search")
    public List<BookDTO> searchBooks(@RequestParam String query) {
        return service.searchBooks(query);
    }


}
