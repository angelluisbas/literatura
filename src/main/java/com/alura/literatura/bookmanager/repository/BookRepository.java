package com.alura.literatura.bookmanager.repository;

import com.alura.literatura.bookmanager.model.Book;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface BookRepository extends JpaRepository<Book, Long> {
    List<Book> findByTitleContainingIgnoreCase(String title);
    List<Book> findByLanguages_Code(String languageCode);
}