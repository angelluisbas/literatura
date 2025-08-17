package com.alura.literatura.bookmanager.repository;

import com.alura.literatura.bookmanager.model.Author;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import java.util.List;
import java.util.Optional;

public interface AuthorRepository extends JpaRepository<Author, Long> {
    Optional<Author> findByName(String name);
    @Query("SELECT a FROM Author a WHERE a.birthYear <= ?1 AND (a.deathYear >= ?1 OR a.deathYear IS NULL)")
    List<Author> findAuthorsAliveInYear(Integer year);
}