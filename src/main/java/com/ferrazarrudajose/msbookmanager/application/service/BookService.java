package com.ferrazarrudajose.msbookmanager.application.service;

import com.ferrazarrudajose.msbookmanager.domain.exception.BookAlreadyExistsException;
import com.ferrazarrudajose.msbookmanager.domain.exception.BookNotFoundException;
import com.ferrazarrudajose.msbookmanager.domain.model.Book;
import com.ferrazarrudajose.msbookmanager.domain.repository.BookRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@RequiredArgsConstructor
public class BookService {

    private final BookRepository repository;

    @Transactional(readOnly = true)
    public List<Book> findAll() {
        return repository.findAll();
    }

    @Transactional(readOnly = true)
    public Book findById(String id) {
        return repository.findById(id)
                .orElseThrow(() -> new BookNotFoundException("ID: " + id));
    }

    @Transactional(readOnly = true)
    public Book findByIsbn(String isbn) {
        return repository.findByIsbn(isbn)
                .orElseThrow(() -> new BookNotFoundException("ISBN: " + isbn));
    }

    @Transactional
    public Book save(Book newBook) {
        if (repository.existsByIsbn(newBook.getIsbn())) {
            throw new BookAlreadyExistsException(newBook.getIsbn());
        }
        return repository.save(newBook);
    }

    @Transactional
    public Book update(String id, Book updateBook) {
        Book book =  repository.findById(id)
                .orElseThrow(() -> new BookNotFoundException("ID: " + id));

        if (!book.getIsbn().equals(updateBook.getIsbn()) &&
                repository.existsByIsbn(updateBook.getIsbn())) {
            throw new BookAlreadyExistsException(updateBook.getIsbn());
        }

        book.setTitle(updateBook.getTitle());
        book.setAuthor(updateBook.getAuthor());
        book.setIsbn(updateBook.getIsbn());
        book.setPublicationYear(updateBook.getPublicationYear());
        book.setStockQuantity(updateBook.getStockQuantity());

        return repository.update(book);
    }

    @Transactional
    public void delete(String id) {
        Book book =  repository.findById(id)
                .orElseThrow(() -> new BookNotFoundException("ID: " + id));

        repository.delete(book);
    }
}
