package com.ferrazarrudajose.msbookmanager.api.controller;

import com.ferrazarrudajose.msbookmanager.application.service.BookService;
import com.ferrazarrudajose.msbookmanager.domain.dto.mapper.BookMapper;
import com.ferrazarrudajose.msbookmanager.domain.dto.request.BookRequestDto;
import com.ferrazarrudajose.msbookmanager.domain.dto.request.BookUpdateDto;
import com.ferrazarrudajose.msbookmanager.domain.dto.response.BookResponseDto;
import com.ferrazarrudajose.msbookmanager.domain.model.Book;
import com.ferrazarrudajose.msbookmanager.infrastructure.doc.BookDocumentation;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RequiredArgsConstructor
@RestController
@RequestMapping("/api/books")
public class BookController implements BookDocumentation {

    private final BookService service;

    @GetMapping("/get-all")
    public ResponseEntity<List<BookResponseDto>> findAll() {
        List<Book> books = service.findAll();
        return ResponseEntity.ok(BookMapper.toListBooks(books));
    }

    @GetMapping("/get-by-id/{id}")
    public ResponseEntity<BookResponseDto> findById(@PathVariable String id) {
        Book book = service.findById(id);
        return ResponseEntity.ok(BookMapper.toDto(book));
    }

    @GetMapping("/get-by-isbn/{isbn}")
    public ResponseEntity<BookResponseDto> findByIsbn(@PathVariable String isbn) {
        Book book = service.findByIsbn(isbn);
        return ResponseEntity.ok(BookMapper.toDto(book));
    }

    @PostMapping("/create")
    public  ResponseEntity<BookResponseDto> save(@RequestBody BookRequestDto bookRequest) {
        Book book = service.save(BookMapper.toBook(bookRequest));
        return ResponseEntity.status(HttpStatus.CREATED).body(BookMapper.toDto(book));
    }

    @PutMapping("/update/{id}")
    public ResponseEntity<BookResponseDto> update(@PathVariable String id, @RequestBody BookUpdateDto updateDto) {
        Book newBook = service.update(id, BookMapper.toUpdateBook(updateDto));
        return ResponseEntity.ok(BookMapper.toDto(newBook));
    }

    @DeleteMapping("/delete/{id}")
    public ResponseEntity<?> delete(@PathVariable String id) {
        service.delete(id);
        return ResponseEntity.status(HttpStatus.NO_CONTENT).build();
    }
}
