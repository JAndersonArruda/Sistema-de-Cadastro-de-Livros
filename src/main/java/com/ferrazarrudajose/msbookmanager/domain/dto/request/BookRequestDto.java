package com.ferrazarrudajose.msbookmanager.domain.dto.request;

public record BookRequestDto(
        String title,
        String author,
        String isbn,
        Integer publicationYear,
        Integer stockQuantity
) {}
