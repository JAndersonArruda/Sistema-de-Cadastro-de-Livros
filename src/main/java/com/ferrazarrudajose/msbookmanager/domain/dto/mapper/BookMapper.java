package com.ferrazarrudajose.msbookmanager.domain.dto.mapper;

import com.ferrazarrudajose.msbookmanager.domain.dto.request.BookRequestDto;
import com.ferrazarrudajose.msbookmanager.domain.dto.request.BookUpdateDto;
import com.ferrazarrudajose.msbookmanager.domain.dto.response.BookResponseDto;
import com.ferrazarrudajose.msbookmanager.domain.model.Book;
import org.modelmapper.ModelMapper;

import java.util.List;

public class BookMapper {

    public static Book toBook(BookRequestDto bookDto) {
        ModelMapper mapper = new ModelMapper();
        return mapper.map(bookDto, Book.class);
    }

    public static Book toUpdateBook(BookUpdateDto updateDto) {
        ModelMapper mapper = new ModelMapper();
        return mapper.map(updateDto, Book.class);
    }

    public static BookResponseDto toDto(Book book) {
        ModelMapper mapper = new ModelMapper();
        return mapper.map(book, BookResponseDto.class);
    }

    public static List<BookResponseDto> toListBooks(List<Book> books) {
        ModelMapper mapper = new ModelMapper();
        return books.stream()
                .map(book -> mapper.map(book, BookResponseDto.class))
                .toList();
    }
}
