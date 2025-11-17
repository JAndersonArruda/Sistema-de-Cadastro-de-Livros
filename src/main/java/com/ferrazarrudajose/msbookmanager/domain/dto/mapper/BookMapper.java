package com.ferrazarrudajose.msbookmanager.domain.dto.mapper;

import com.ferrazarrudajose.msbookmanager.domain.dto.request.BookRequestDto;
import com.ferrazarrudajose.msbookmanager.domain.dto.request.BookUpdateDto;
import com.ferrazarrudajose.msbookmanager.domain.dto.response.BookResponseDto;
import com.ferrazarrudajose.msbookmanager.domain.model.Book;
import org.modelmapper.ModelMapper;
import org.modelmapper.convention.MatchingStrategies;

import java.util.List;

public class BookMapper {

    private static final ModelMapper mapper = new ModelMapper();

    public static Book toBook(BookRequestDto bookDto) {
        return mapper.map(bookDto, Book.class);
    }

    public static Book toUpdateBook(BookUpdateDto updateDto) {
        return mapper.map(updateDto, Book.class);
    }

    public static BookResponseDto toDto(Book book) {
        return mapper.map(book, BookResponseDto.class);
    }

    public static List<BookResponseDto> toListBooks(List<Book> books) {
        return books.stream()
                .map(book -> mapper.map(book, BookResponseDto.class))
                .toList();
    }
}
