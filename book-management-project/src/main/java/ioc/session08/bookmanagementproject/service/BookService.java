package ioc.session08.bookmanagementproject.service;

import ioc.session08.bookmanagementproject.dto.BookCreateDTO;
import ioc.session08.bookmanagementproject.dto.BookResponseDTO; // Import DTO mới
import ioc.session08.bookmanagementproject.entity.Book;
import ioc.session08.bookmanagementproject.repository.BookRepository;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.nio.file.*;
import java.util.UUID;

@Service
public class BookService {

    private final BookRepository bookRepository;

    @Value("${upload.path:uploads/}")
    private String uploadPath;

    public BookService(BookRepository bookRepository) {
        this.bookRepository = bookRepository;
    }

    public BookResponseDTO createBook(BookCreateDTO dto) {
        String savedFileName = null;

        if (dto.getCoverImage() != null && !dto.getCoverImage().isEmpty()) {
            MultipartFile file = dto.getCoverImage();
            try {
                Path root = Paths.get(uploadPath);
                if (!Files.exists(root)) {
                    Files.createDirectories(root);
                }
                savedFileName = UUID.randomUUID().toString() + "_" + file.getOriginalFilename();
                Files.copy(file.getInputStream(), root.resolve(savedFileName), StandardCopyOption.REPLACE_EXISTING);
            } catch (IOException e) {
                throw new RuntimeException("Lỗi lưu file ảnh: " + e.getMessage());
            }
        }

        Book book = new Book();
        book.setTitle(dto.getTitle());
        book.setAuthor(dto.getAuthor());
        book.setStock(dto.getStock());
        book.setCoverUrl(savedFileName);

        Book savedBook = bookRepository.save(book);

        BookResponseDTO responseDTO = new BookResponseDTO();
        responseDTO.setId(savedBook.getId());
        responseDTO.setTitle(savedBook.getTitle());
        responseDTO.setAuthor(savedBook.getAuthor());
        responseDTO.setStock(savedBook.getStock());
        responseDTO.setCoverUrl(savedBook.getCoverUrl());

        return responseDTO;
    }
}