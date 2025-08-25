package com.alura.literatura.domain.book;

import com.alura.literatura.api.GutendexClient;
import com.alura.literatura.domain.book.dto.BookDTO;
import org.springframework.stereotype.Service;

import java.io.IOException;
import java.util.List;

@Service
public class BookService {

    private final GutendexClient gutendexClient;

    public BookService() {
        this.gutendexClient = new GutendexClient();
    }

    public List<BookDTO> searchBooks(String query) {
        try {
            return gutendexClient.searchBooks(query);
        } catch (IOException | InterruptedException e) {
            e.printStackTrace();
            return List.of();
        }
    }
}
