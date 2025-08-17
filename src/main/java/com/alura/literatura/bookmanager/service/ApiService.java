package com.alura.literatura.bookmanager.service;

import com.alura.literatura.bookmanager.model.Author;
import com.alura.literatura.bookmanager.model.Book;
import com.alura.literatura.bookmanager.model.Language;
import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;
import java.io.IOException;
import java.util.HashSet;
import java.util.Set;

@Service
public class ApiService {
    private static final String GUTENDEX_API = "https://gutendex.com/books?search=";

    @Autowired
    private RestTemplate restTemplate;

    @Autowired
    private DatabaseService databaseService;


    public Book searchBookByTitle(String title) throws IOException {
        String url = GUTENDEX_API + title.replace(" ", "%20");
        String response = restTemplate.getForObject(url, String.class);

        ObjectMapper mapper = new ObjectMapper();
        JsonNode root = mapper.readTree(response);
        JsonNode results = root.path("results");

        if (results.isEmpty()) {
            return null;
        }

        JsonNode firstBook = results.get(0);
        Book book = new Book();
        book.setTitle(firstBook.path("title").asText());
        book.setDownloadCount(firstBook.path("download_count").asInt());

        Set<Author> authors = new HashSet<>();
        for (JsonNode authorNode : firstBook.path("authors")) {
            Author author = new Author();
            author.setName(authorNode.path("name").asText());
            author.setBirthYear(authorNode.path("birth_year").asInt(0));
            author.setDeathYear(authorNode.path("death_year").asInt(0));
            authors.add(author);
        }
        book.setAuthors(authors);

        Set<Language> languages = new HashSet<>();
        for (JsonNode languageNode : firstBook.path("languages")) {
            Language language = new Language();
            language.setCode(languageNode.asText());
            languages.add(language);
        }
        book.setLanguages(languages);

        return databaseService.saveBook(book);
    }

}