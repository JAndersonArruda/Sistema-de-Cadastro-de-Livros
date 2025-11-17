package com.ferrazarrudajose.msbookmanager.domain.exception;

public class BookAlreadyExistsException extends RuntimeException {
    public BookAlreadyExistsException(String isbn) {
        super("A book with this ISBN already exists: " + isbn);
    }
}
