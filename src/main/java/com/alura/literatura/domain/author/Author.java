package com.alura.literatura.domain.author;

import com.alura.literatura.domain.book.Book;
import jakarta.persistence.*;
import lombok.*;

import java.util.HashSet;
import java.util.Set;

@Entity
@Table(name = "authors")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Author {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String name;
    private String birthYear;
    private String deathYear;

    @ManyToMany(mappedBy = "authors")
    private Set<Book> books = new HashSet<>();
}
