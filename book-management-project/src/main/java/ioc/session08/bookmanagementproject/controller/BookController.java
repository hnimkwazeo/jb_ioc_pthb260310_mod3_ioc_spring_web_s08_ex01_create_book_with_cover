package ioc.session08.bookmanagementproject.controller;

import ioc.session08.bookmanagementproject.common.response.ApiResponse;
import ioc.session08.bookmanagementproject.dto.BookCreateDTO;
import ioc.session08.bookmanagementproject.dto.BookResponseDTO;
import ioc.session08.bookmanagementproject.service.BookService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/books")
public class BookController {

    private final BookService bookService;

    public BookController(BookService bookService) {
        this.bookService = bookService;
    }

    @PostMapping
    public ResponseEntity<ApiResponse<BookResponseDTO>> createBook(@ModelAttribute BookCreateDTO dto) {
        BookResponseDTO responseData = bookService.createBook(dto);

        ApiResponse<BookResponseDTO> response = new ApiResponse<>(
                true,
                "Thêm mới sách thành công!",
                responseData,
                null,
                HttpStatus.CREATED
        );

        return new ResponseEntity<>(response, HttpStatus.CREATED);
    }
}