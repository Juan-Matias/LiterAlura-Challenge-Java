package com.alura.literatura.api;

import com.alura.literatura.domain.book.dto.BookDTO;
import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;

import java.io.IOException;
import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.util.ArrayList;
import java.util.List;

public class GutendexClient {

    private static final String BASE_URL = "https://gutendex.com/books";

    private final HttpClient client;
    private final ObjectMapper mapper;

    public GutendexClient() {
        this.client = HttpClient.newHttpClient();
        this.mapper = new ObjectMapper();
    }

    public List<BookDTO> searchBooks(String query) throws IOException, InterruptedException {
        String url = BASE_URL + "?search=" + query.replace(" ", "%20");

        HttpRequest request = HttpRequest.newBuilder()
                .uri(URI.create(url))
                .GET()
                .build();

        HttpResponse<String> response = client.send(request, HttpResponse.BodyHandlers.ofString());
        String json = response.body();

        List<BookDTO> books = new ArrayList<>();
        JsonNode root = mapper.readTree(json);
        JsonNode results = root.get("results");

        if (results != null && results.isArray()) {
            for (JsonNode node : results) {
                Long id = node.get("id").asLong();
                String title = node.get("title").asText();
                int downloadCount = node.get("download_count").asInt();

                books.add(new BookDTO(id, title, downloadCount));
            }
        }

        return books;
    }
}

