package com.ferrazarrudajose.msbookmanager.infrastructure.doc;

import com.ferrazarrudajose.msbookmanager.domain.dto.request.BookRequestDto;
import com.ferrazarrudajose.msbookmanager.domain.dto.request.BookUpdateDto;
import com.ferrazarrudajose.msbookmanager.domain.dto.response.BookResponseDto;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.enums.ParameterIn;
import io.swagger.v3.oas.annotations.media.*;
import io.swagger.v3.oas.annotations.parameters.RequestBody;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.http.ResponseEntity;

import java.util.List;

@Tag(name = "Books", description = "Operations related to books")
public interface BookDocumentation {

    @Operation(
            summary = "Retrieve all books",
            description = "Returns a list of all registered books",
            responses = {
                    @ApiResponse(
                            responseCode = "200",
                            description = "Books retrieved successfully",
                            content = @Content(
                                    mediaType = "application/json",
                                    array = @ArraySchema(
                                            schema = @Schema(implementation = BookResponseDto.class)
                                    )
                            )
                    ),
                    @ApiResponse(
                            responseCode = "500",
                            description = "Unexpected internal server error",
                            content = @Content(
                                    mediaType = "application/json",
                                    schema = @Schema(implementation = ErrorResponse.class),
                                    examples = @ExampleObject(
                                            value = """
                                                    {
                                                        "status": 500,
                                                        "message": "Unexpected server error",
                                                        "timestamp": "2025-01-17T10:45:32Z"
                                                    }
                                                    """
                                    )
                            )
                    )
            }
    )
    ResponseEntity<List<BookResponseDto>> findAll();


    @Operation(
            summary = "Retrieve book by ID",
            description = "Returns the book corresponding to the specified ID",
            responses = {
                    @ApiResponse(
                            responseCode = "200",
                            description = "Book retrieved successfully",
                            content = @Content(
                                    mediaType = "application/json",
                                    schema = @Schema(implementation = BookResponseDto.class)
                            )
                    ),
                    @ApiResponse(
                            responseCode = "404",
                            description = "Book not found",
                            content = @Content(
                                    mediaType = "application/json",
                                    schema = @Schema(implementation = ErrorResponse.class),
                                    examples = @ExampleObject(
                                            value = """
                                                    {
                                                        "status": 404,
                                                        "message": "Book with ID 8f2a92b1c9d04c7e8c2f was not found.",
                                                        "timestamp": "2025-01-17T10:45:32Z"
                                                    }
                                                    """
                                    )
                            )
                    )
            }
    )
    ResponseEntity<BookResponseDto> findById(String id);


    @Operation(
            summary = "Retrieve book by ISBN",
            description = "Returns the book corresponding to the specified ISBN",
            responses = {
                    @ApiResponse(
                            responseCode = "200",
                            description = "Book retrieved successfully",
                            content = @Content(
                                    mediaType = "application/json",
                                    schema = @Schema(implementation = BookResponseDto.class)
                            )
                    ),
                    @ApiResponse(
                            responseCode = "404",
                            description = "Book not found",
                            content = @Content(
                                    mediaType = "application/json",
                                    schema = @Schema(implementation = ErrorResponse.class),
                                    examples = @ExampleObject(
                                            value = """
                                                    {
                                                        "status": 404,
                                                        "message": "Book with ISBN 9780134685991 was not found.",
                                                        "timestamp": "2025-01-17T10:45:32Z"
                                                    }
                                                    """
                                    )
                            )
                    )
            }
    )
    ResponseEntity<BookResponseDto> findByIsbn(String isbn);


    @Operation(
            summary = "Create a new book",
            description = "Creates and returns a newly registered book.",
            requestBody = @RequestBody(
                    required = true,
                    description = "Book data to be created",
                    content = @Content(
                            mediaType = "application/json",
                            schema = @Schema(implementation = BookRequestDto.class)
                    )
            ),
            responses = {
                    @ApiResponse(
                            responseCode = "201",
                            description = "Book created successfully",
                            content = @Content(
                                    mediaType = "application/json",
                                    schema = @Schema(implementation = BookResponseDto.class)
                            )
                    ),
                    @ApiResponse(
                            responseCode = "409",
                            description = "Book already exists",
                            content = @Content(
                                    mediaType = "application/json",
                                    schema = @Schema(implementation = ErrorResponse.class),
                                    examples = @ExampleObject(
                                            value = """
                                                    {
                                                        "status": 409,
                                                        "message": "A book with this ISBN already exists: 9780134685991",
                                                        "timestamp": "2025-01-17T10:45:32Z"
                                                    }
                                                    """
                                    )
                            )
                    ),
                    @ApiResponse(
                            responseCode = "400",
                            description = "Invalid input data",
                            content = @Content(
                                    mediaType = "application/json",
                                    schema = @Schema(implementation = ErrorResponse.class),
                                    examples = @ExampleObject(
                                            value = """
                                                    {
                                                        "status": 400,
                                                        "message": "Invalid field value",
                                                        "timestamp": "2025-01-17T10:45:32Z"
                                                    }
                                                    """
                                    )
                            )
                    )
            }
    )
    ResponseEntity<BookResponseDto> save(BookRequestDto bookRequest);


    @Operation(
            summary = "Update book by ID",
            description = "Updates and returns the book corresponding to the specified ID.",
            parameters = {
                    @Parameter(
                            name = "id",
                            description = "ID of the book to update",
                            required = true,
                            in = ParameterIn.PATH
                    )
            },
            requestBody = @RequestBody(
                    required = true,
                    description = "Updated book data",
                    content = @Content(
                            mediaType = "application/json",
                            schema = @Schema(implementation = BookUpdateDto.class)
                    )
            ),
            responses = {
                    @ApiResponse(
                            responseCode = "200",
                            description = "Book updated successfully",
                            content = @Content(
                                    mediaType = "application/json",
                                    schema = @Schema(implementation = BookResponseDto.class)
                            )
                    ),
                    @ApiResponse(
                            responseCode = "404",
                            description = "Book not found",
                            content = @Content(
                                    mediaType = "application/json",
                                    schema = @Schema(implementation = ErrorResponse.class),
                                    examples = @ExampleObject(
                                            value = """
                                                    {
                                                        "status": 404,
                                                        "message": "Book with ID 8f2a92b1c9d04c7e8c2f was not found.",
                                                        "timestamp": "2025-01-17T10:45:32Z"
                                                    }
                                                    """
                                    )
                            )
                    ),
                    @ApiResponse(
                            responseCode = "400",
                            description = "Invalid update data",
                            content = @Content(
                                    mediaType = "application/json",
                                    schema = @Schema(implementation = ErrorResponse.class)
                            )
                    )
            }
    )
    ResponseEntity<BookResponseDto> update(String id, BookUpdateDto updateDto);


    @Operation(
            summary = "Delete book by ID",
            description = "Deletes the book corresponding to the specified ID.",
            parameters = {
                    @Parameter(
                            name = "id",
                            description = "ID of the book to delete",
                            required = true,
                            in = ParameterIn.PATH
                    )
            },
            responses = {
                    @ApiResponse(responseCode = "200", description = "Book deleted successfully"),
                    @ApiResponse(
                            responseCode = "404",
                            description = "Book not found",
                            content = @Content(
                                    mediaType = "application/json",
                                    schema = @Schema(implementation = ErrorResponse.class),
                                    examples = @ExampleObject(
                                            value = """
                                                    {
                                                        "status": 404,
                                                        "message": "Book with ID 8f2a92b1c9d04c7e8c2f was not found.",
                                                        "timestamp": "2025-01-17T10:45:32Z"
                                                    }
                                                    """
                                    )
                            )
                    )
            }
    )
    ResponseEntity<?> delete(String id);
}
