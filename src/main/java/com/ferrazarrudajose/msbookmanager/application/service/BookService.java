package com.ferrazarrudajose.msbookmanager.application.service;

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
                .orElseThrow(() -> new BookNotFoundException(id));
    }

    @Transactional
    public Book save(Book newBook) {
        return repository.save(newBook);
    }

    @Transactional
    public Book update(String id, Book updateBook) {
        Book book =  repository.findById(id)
                .orElseThrow(() -> new BookNotFoundException(id));

        book.setTitle(updateBook.getTitle());

        return repository.save(book);
    }

    @Transactional
    public void delete(String id) {
        Book book =  repository.findById(id)
                .orElseThrow(() -> new BookNotFoundException(id));

        repository.delete(book);
    }
}
