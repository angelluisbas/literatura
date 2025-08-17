package com.alura.literatura.bookmanager.service;


import com.alura.literatura.bookmanager.model.Author;
import com.alura.literatura.bookmanager.model.Book;
import com.alura.literatura.bookmanager.model.Language;
import com.alura.literatura.bookmanager.repository.AuthorRepository;
import com.alura.literatura.bookmanager.repository.BookRepository;
import com.alura.literatura.bookmanager.repository.LanguageRepository;
import jakarta.transaction.Transactional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.HashSet;
import java.util.List;
import java.util.Set;

@Service
public class DatabaseService {
    @Autowired
    private BookRepository bookRepository;

    @Autowired
    private AuthorRepository authorRepository;

    @Autowired
    private LanguageRepository languageRepository;

    @Transactional
    public Book saveBook(Book book) {
        // Primero guarda los autores si no existen
        Set<Author> managedAuthors = new HashSet<>();
        for (Author author : book.getAuthors()) {
            Author existingAuthor = authorRepository.findByName(author.getName())
                    .orElseGet(() -> authorRepository.save(author));
            managedAuthors.add(existingAuthor);
        }
        book.setAuthors(managedAuthors);

        // Luego guarda los idiomas si no existen
        Set<Language> managedLanguages = new HashSet<>();
        for (Language language : book.getLanguages()) {
            Language existingLanguage = languageRepository.findByCode(language.getCode())
                    .orElseGet(() -> languageRepository.save(language));
            managedLanguages.add(existingLanguage);
        }
        book.setLanguages(managedLanguages);

        // Finalmente guarda el libro
        return bookRepository.save(book);
    }

    public List<Book> getAllBooks() {
        return bookRepository.findAll();
    }

    public List<Author> getAllAuthors() {
        return authorRepository.findAll();
    }

    public List<Author> getAuthorsAliveInYear(Integer year) {
        return authorRepository.findAuthorsAliveInYear(year);
    }

    public List<Book> getBooksByLanguage(String languageCode) {
        return bookRepository.findByLanguages_Code(languageCode);
    }
}