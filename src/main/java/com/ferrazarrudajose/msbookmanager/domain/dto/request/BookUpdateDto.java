package com.ferrazarrudajose.msbookmanager.domain.dto.request;

public record BookUpdateDto(
        String title,
        String author,
        String isbn,
        Integer publicationYear,
        Integer stockQuantity
) {}
