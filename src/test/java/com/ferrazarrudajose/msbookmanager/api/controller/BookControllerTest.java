package com.ferrazarrudajose.msbookmanager.api.controller;

import com.ferrazarrudajose.msbookmanager.application.service.BookService;
import com.ferrazarrudajose.msbookmanager.domain.dto.request.BookRequestDto;
import com.ferrazarrudajose.msbookmanager.domain.dto.request.BookUpdateDto;
import com.ferrazarrudajose.msbookmanager.domain.dto.response.BookResponseDto;
import com.ferrazarrudajose.msbookmanager.domain.exception.BookAlreadyExistsException;
import com.ferrazarrudajose.msbookmanager.domain.exception.BookNotFoundException;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.ferrazarrudajose.msbookmanager.domain.model.Book;
import org.junit.jupiter.api.Test;
import org.mockito.Mockito;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.http.MediaType;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.test.web.servlet.MockMvc;

import java.util.List;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.eq;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@WebMvcTest(BookController.class)
class BookControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @Autowired
    private ObjectMapper json;

    @MockitoBean
    private BookService service;

    private BookResponseDto mockResponse() {
        return new BookResponseDto(
                "1",
                "Clean Code",
                "Robert Martin",
                "9780134685991",
                2008,
                10
        );
    }

    @Test
    void shouldReturn_200_WhenFindingAllBooks() throws Exception {
        Mockito.when(service.findAll()).thenReturn(List.of());

        mockMvc.perform(get("/api/books/get-all"))
                .andExpect(status().isOk());
    }

    @Test
    void shouldReturn_200_WhenFindingBookById() throws Exception {
        Mockito.when(service.findById("1")).thenReturn(new Book(
                "1", "Clean Code", "Robert Martin", "9780134685991", 2008, 10
        ));

        mockMvc.perform(get("/api/books/get-by-id/1"))
                .andExpect(status().isOk());
    }

    @Test
    void shouldReturn_404_WhenBookIdDoesNotExist() throws Exception {
        Mockito.when(service.findById("1"))
                .thenThrow(new BookNotFoundException("ID: 1"));

        mockMvc.perform(get("/api/books/get-by-id/1"))
                .andExpect(status().isNotFound());
    }

    @Test
    void shouldReturn_201_WhenCreatingBookSuccessfully() throws Exception {
        BookRequestDto request = new BookRequestDto(
                "Clean Code", "Robert Martin", "9780134685991", 2008, 10
        );

        BookResponseDto response = mockResponse();

        Mockito.when(service.save(any())).thenReturn(new Book(
                response.getId(),
                response.getTitle(),
                response.getAuthor(),
                response.getIsbn(),
                response.getPublicationYear(),
                response.getStockQuantity()
        ));

        mockMvc.perform(post("/api/books/create")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(json.writeValueAsString(request)))
                .andExpect(status().isCreated())
                .andExpect(jsonPath("$.title").value("Clean Code"));
    }

    @Test
    void shouldReturn_409_WhenIsbnAlreadyExists() throws Exception {
        BookRequestDto request = new BookRequestDto(
                "Clean Code", "Robert Martin", "9780134685991", 2008, 10
        );

        Mockito.when(service.save(any()))
                .thenThrow(new BookAlreadyExistsException("9780134685991"));

        mockMvc.perform(post("/api/books/create")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(json.writeValueAsString(request)))
                .andExpect(status().isConflict());
    }

    @Test
    void shouldReturn_200_WhenUpdatingBookSuccessfully() throws Exception {
        BookUpdateDto update = new BookUpdateDto(
                "Clean Coder", "Robert Martin", "9780137081073", 2011, 5
        );

        Mockito.when(service.update(eq("1"), any()))
                .thenReturn(new Book(
                        "1", "Clean Coder", "Robert Martin", "9780137081073", 2011, 5
                ));

        mockMvc.perform(put("/api/books/update/1")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(json.writeValueAsString(update)))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.title").value("Clean Coder"));
    }

    @Test
    void shouldReturn_404_WhenUpdatingNonExistingBook() throws Exception {
        BookUpdateDto update = new BookUpdateDto(
                "Title", "Author", "123", 2020, 5
        );

        Mockito.when(service.update(eq("1"), any()))
                .thenThrow(new BookNotFoundException("ID: 1"));

        mockMvc.perform(put("/api/books/update/1")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(json.writeValueAsString(update)))
                .andExpect(status().isNotFound());
    }

    @Test
    void shouldReturn_204_WhenDeletingBookSuccessfully() throws Exception {
        Mockito.doNothing().when(service).delete("1");

        mockMvc.perform(delete("/api/books/delete/1"))
                .andExpect(status().isNoContent());
    }

    @Test
    void shouldReturn_404_WhenDeletingNonExistingBook() throws Exception {
        Mockito.doThrow(new BookNotFoundException("ID: 1"))
                .when(service).delete("1");

        mockMvc.perform(delete("/api/books/delete/1"))
                .andExpect(status().isNotFound());
    }
}
