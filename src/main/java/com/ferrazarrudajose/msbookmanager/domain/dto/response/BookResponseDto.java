package com.ferrazarrudajose.msbookmanager.domain.dto.response;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter @Setter
@NoArgsConstructor
@AllArgsConstructor
public class BookResponseDto {

    private String id;
    private String title;
    private String author;
    private String isbn;
    private Integer publicationYear;
    private Integer stockQuantity;
}
