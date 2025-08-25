package com.alura.literatura.domain.book.dto;


import com.fasterxml.jackson.annotation.JsonIgnoreProperties;

@JsonIgnoreProperties(ignoreUnknown = true)
public record BookDTO(
        Long id,
        String title,
        int downloadCount
) {}