package com.ferrazarrudajose.msbookmanager.application.service;

import com.ferrazarrudajose.msbookmanager.domain.exception.BookAlreadyExistsException;
import com.ferrazarrudajose.msbookmanager.domain.exception.BookNotFoundException;
import com.ferrazarrudajose.msbookmanager.domain.model.Book;
import com.ferrazarrudajose.msbookmanager.domain.repository.BookRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.Mockito;

import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

class BookServiceTest {

    private BookRepository repository;
    private BookService service;

    @BeforeEach
    void setup() {
        repository = Mockito.mock(BookRepository.class);
        service = new BookService(repository);
    }

    private Book mockBook() {
        return new Book(
                "1",
                "Clean Code",
                "Robert Martin",
                "9780134685991",
                2008,
                10
        );
    }

    @Test
    void shouldReturn_200_WhenListingAllBooks() {
        when(repository.findAll()).thenReturn(List.of(mockBook()));

        List<Book> books = service.findAll();

        assertEquals(1, books.size());
        verify(repository, times(1)).findAll();
    }

    @Test
    void shouldReturn_200_WhenFindingBookById() {
        when(repository.findById("1")).thenReturn(Optional.of(mockBook()));

        Book result = service.findById("1");

        assertEquals("Clean Code", result.getTitle());
    }

    @Test
    void shouldReturn_404_WhenBookIdNotFound() {
        when(repository.findById("1")).thenReturn(Optional.empty());

        assertThrows(BookNotFoundException.class, () -> service.findById("1"));
    }

    @Test
    void shouldReturn_200_WhenFindingBookByIsbn() {
        when(repository.findByIsbn("9780134685991")).thenReturn(Optional.of(mockBook()));

        Book result = service.findByIsbn("9780134685991");

        assertEquals("Clean Code", result.getTitle());
    }

    @Test
    void shouldReturn_404_WhenIsbnNotFound() {
        when(repository.findByIsbn("000")).thenReturn(Optional.empty());

        assertThrows(BookNotFoundException.class, () -> service.findByIsbn("000"));
    }

    @Test
    void shouldReturn_201_WhenSavingBook() {
        Book book = mockBook();
        when(repository.existsByIsbn(book.getIsbn())).thenReturn(false);
        when(repository.save(book)).thenReturn(book);

        Book result = service.save(book);

        assertEquals("Clean Code", result.getTitle());
        verify(repository).save(book);
    }

    @Test
    void shouldReturn_409_WhenIsbnAlreadyExistsOnSave() {
        Book book = mockBook();
        when(repository.existsByIsbn(book.getIsbn())).thenReturn(true);

        assertThrows(BookAlreadyExistsException.class, () -> service.save(book));
    }

    @Test
    void shouldReturn_200_WhenUpdatingBook() {
        Book original = mockBook();
        Book updated = new Book(
                "1",
                "Clean Coder",
                "Robert Martin",
                "9780137081073",
                2011,
                5
        );

        when(repository.findById("1")).thenReturn(Optional.of(original));
        when(repository.existsByIsbn(updated.getIsbn())).thenReturn(false);
        when(repository.update(original)).thenReturn(original);

        Book result = service.update("1", updated);

        assertEquals("Clean Coder", result.getTitle());
    }

    @Test
    void shouldReturn_409_WhenUpdatingAndIsbnAlreadyExists() {
        Book original = mockBook();
        Book updated = new Book(
                "1",
                "Any Title",
                "Author",
                "9999999999999",
                2020,
                5
        );

        when(repository.findById("1")).thenReturn(Optional.of(original));
        when(repository.existsByIsbn(updated.getIsbn())).thenReturn(true);

        assertThrows(BookAlreadyExistsException.class, () -> service.update("1", updated));
    }

    @Test
    void shouldReturn_404_WhenUpdatingNonExistingBook() {
        when(repository.findById("1")).thenReturn(Optional.empty());

        assertThrows(BookNotFoundException.class, () -> service.update("1", mockBook()));
    }

    @Test
    void shouldReturn_204_WhenDeletingBookSuccessfully() {
        Book book = mockBook();
        when(repository.findById("1")).thenReturn(Optional.of(book));

        assertDoesNotThrow(() -> service.delete("1"));
        verify(repository).delete(book);
    }

    @Test
    void shouldReturn_404_WhenDeletingBookNotFound() {
        when(repository.findById("1")).thenReturn(Optional.empty());

        assertThrows(BookNotFoundException.class, () -> service.delete("1"));
    }
}
