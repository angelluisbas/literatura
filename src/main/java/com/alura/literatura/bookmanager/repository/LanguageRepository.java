package com.alura.literatura.bookmanager.repository;
import com.alura.literatura.bookmanager.model.Language;

import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface LanguageRepository extends JpaRepository<Language, Long> {
    Optional<Language> findByCode(String code);
}