package com.ferrazarrudajose.msbookmanager.domain.dto.response;

public record BookResponseDto(
        String id,
        String title,
        String author,
        String isbn,
        Integer publicationYear,
        Integer stockQuantity
) {}
