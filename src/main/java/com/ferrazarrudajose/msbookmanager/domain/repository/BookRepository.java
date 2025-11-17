package com.ferrazarrudajose.msbookmanager.domain.repository;

import com.ferrazarrudajose.msbookmanager.domain.model.Book;

import java.util.List;
import java.util.Optional;

public interface BookRepository {

    List<Book> findAll();

    Optional<Book> findById(String id);

    Optional<Book> findByIsbn(String isbn);

    Book save(Book newBook);

    Book update(Book book);

    void delete(Book book);

    boolean existsByIsbn(String isbn);
}
