package com.alura.literatura.bookmanager.model;

import lombok.Data;
import jakarta.persistence.*;

import java.util.Objects;
import java.util.Set;

@Data
@Entity
public class Language {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String code;

   // @ManyToMany(mappedBy = "languages")
   @ManyToMany(fetch = FetchType.EAGER)
    private Set<Book> books;

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Language language = (Language) o;
        return Objects.equals(code, language.code);
    }

    @Override
    public int hashCode() {
        return Objects.hash(code);
    }
}