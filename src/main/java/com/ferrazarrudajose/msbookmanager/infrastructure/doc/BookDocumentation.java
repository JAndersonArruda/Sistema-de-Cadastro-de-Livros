package com.ferrazarrudajose.msbookmanager.infrastructure.doc;

import com.ferrazarrudajose.msbookmanager.domain.dto.request.BookRequestDto;
import com.ferrazarrudajose.msbookmanager.domain.dto.request.BookUpdateDto;
import com.ferrazarrudajose.msbookmanager.domain.dto.response.BookResponseDto;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.enums.ParameterIn;
import io.swagger.v3.oas.annotations.media.ArraySchema;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.ExampleObject;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.parameters.RequestBody;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.http.ResponseEntity;

import java.util.List;

@Tag(name = "Books", description = "Operation related to books")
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
//                    @ApiResponse(
//                            responseCode = "500",
//                            description = "Internal server error",
//                            content = @Content(
//                                    mediaType = "application/json",
//                                    schema = @Schema(implementation = InternalErrorServer.class),
//                                    examples = @ExampleObject(
//                                            value = """
//                                                    {
//                                                        "message": ""Unexpected server error",
//                                                        "traceId": "e123abc456"
//                                                    }
//                                                    """
//                                    )
//                            )
//                    )
            }
    )
    ResponseEntity<List<BookResponseDto>> findAll();

    @Operation(
            summary = "Retrieve book by id",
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
//                    @ApiResponse(
//                            responseCode = "404",
//                            description = "Book not found",
//                            content = @Content(
//                                    mediaType = "application/json",
//                                    schema = @Schema(implementation = NotFoundError.class),
//                                    examples = @ExampleObject(
//                                            name = "Book not found",
//                                            value = """
//                                                   {
//                                                        "message": "Book with ID e123abc456 was not found.",
//                                                        "resourceId": "e123abc456"
//                                                   }
//                                                   """
//                                    )
//                            )
//                    )
            }
    )
    ResponseEntity<BookResponseDto> findById(String id);

    @Operation(
            summary = "Create a new book",
            description = "Creates and returns newly registered book.",
            requestBody = @RequestBody(
                    required = true,
                    description = "Book data to be created",
                    content = @Content(
                            mediaType = "application/json",
                            schema = @Schema(implementation = BookRequestDto.class),
                            examples = @ExampleObject(
                                    name = "Create book example",
                                    value = """
                                            {
                                            }
                                            """
                            )
                    )
            ),
            responses = {
                    @ApiResponse(
                            responseCode = "201",
                            description = "Book created successfully",
                            content = @Content(
                                    mediaType = "application/json",
                                    schema = @Schema(implementation = BookResponseDto.class),
                                    examples = @ExampleObject(
                                            name = "Create book example",
                                            value = """
                                                    {
                                                    }
                                                    """
                                    )
                            )
                    )
            }
    )
    ResponseEntity<BookResponseDto> save(BookRequestDto bookRequest);

    @Operation(
            summary = "Updates books by ID",
            description = "Updates and returns the event corresponding to the specified ID.",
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
                    description = "Update book data",
                    content = @Content(
                            mediaType = "application/json",
                            schema = @Schema(implementation = BookRequestDto.class),
                            examples = @ExampleObject(
                                    name = "Update book example",
                                    value = """
                                            {
                                            }
                                            """
                            )
                    )
            ),
            responses = {
                    @ApiResponse(
                            responseCode = "200",
                            description = "Book updated successfully",
                            content = @Content(
                                    mediaType = "application/json",
                                    schema = @Schema(implementation = BookResponseDto.class),
                                    examples =  @ExampleObject(
                                            name = "Update book example",
                                            value = """
                                                    {
                                                    }
                                                    """
                                    )
                            )
                    ),
//                    @ApiResponse(
//                            responseCode = "400",
//                            description = "Invalid input data",
//                            content = @Content(
//                                    mediaType = "application/json",
//                                    schema = @Schema(implementation = BadRequestError.class),
//                                    examples = @ExampleObject(
//                                            name = "Bad Request Example",
//                                            value = """
//                                                    {
//                                                      "message": "Invalid field value",
//                                                      "field": "cep",
//                                                      "rejectedValue": "00000"
//                                                    }
//                                                    """
//                                    )
//                            )
//                    )
            }
    )
    ResponseEntity<BookResponseDto> update(String id, BookUpdateDto updateDto);

    @Operation(
            summary = "Delete book by id",
            description = "Delete the event corresponding to the specified ID.",
            parameters = {
                    @Parameter(
                            name = "id",
                            description = "ID of the book to delete",
                            required = true,
                            in = ParameterIn.PATH
                    )
            },
            responses = {
                    @ApiResponse(
                            responseCode = "200",
                            description = "Book Deleted successfully"
                    )
            }
    )
    ResponseEntity<?> delete(String id);
}
