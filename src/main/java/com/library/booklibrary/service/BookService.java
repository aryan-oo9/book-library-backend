package com.library.booklibrary.service;

import com.library.booklibrary.dto.BookRequest;
import com.library.booklibrary.dto.BookResponse;
import com.library.booklibrary.entity.Book;
import com.library.booklibrary.entity.User;
import com.library.booklibrary.exception.ResourceNotFoundException;
import com.library.booklibrary.repository.BookRepository;
import com.library.booklibrary.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class BookService {

    private final BookRepository bookRepository;
    private final UserRepository userRepository;

    private Long getCurrentUserId() {
        String username = SecurityContextHolder.getContext().getAuthentication().getName();
        User user = userRepository.findByUsername(username)
                .orElseThrow(() -> new ResourceNotFoundException("User not found"));
        return user.getId();
    }

    private BookResponse convertToResponse(Book book) {
        return new BookResponse(
                book.getId(),
                book.getTitle(),
                book.getAuthor(),
                book.getGenre(),
                book.getDescription(),
                book.getReadingStatus(),
                book.getCreatedAt(),
                book.getUpdatedAt()
        );
    }

    public List<BookResponse> getAllBooks() {
        Long userId = getCurrentUserId();
        return bookRepository.findByUserId(userId)
                .stream()
                .map(this::convertToResponse)
                .collect(Collectors.toList());
    }

    public BookResponse getBookById(Long id) {
        Long userId = getCurrentUserId();
        Book book = bookRepository.findByIdAndUserId(id, userId)
                .orElseThrow(() -> new ResourceNotFoundException("Book not found or you don't have access"));
        return convertToResponse(book);
    }

    public BookResponse createBook(BookRequest request) {
        Long userId = getCurrentUserId();
        User user = userRepository.findById(userId)
                .orElseThrow(() -> new ResourceNotFoundException("User not found"));

        Book book = new Book();
        book.setTitle(request.getTitle());
        book.setAuthor(request.getAuthor());
        book.setGenre(request.getGenre());
        book.setDescription(request.getDescription());
        book.setReadingStatus(request.getReadingStatus() != null ? request.getReadingStatus() : "to-read");
        book.setUser(user);

        Book savedBook = bookRepository.save(book);
        return convertToResponse(savedBook);
    }

    public BookResponse updateBook(Long id, BookRequest request) {
        Long userId = getCurrentUserId();
        Book book = bookRepository.findByIdAndUserId(id, userId)
                .orElseThrow(() -> new ResourceNotFoundException("Book not found or you don't have access"));

        book.setTitle(request.getTitle());
        book.setAuthor(request.getAuthor());
        book.setGenre(request.getGenre());
        book.setDescription(request.getDescription());
        book.setReadingStatus(request.getReadingStatus());

        Book updatedBook = bookRepository.save(book);
        return convertToResponse(updatedBook);
    }

    @Transactional
    public void deleteBook(Long id) {
        Long userId = getCurrentUserId();
        Book book = bookRepository.findByIdAndUserId(id, userId)
                .orElseThrow(() -> new ResourceNotFoundException("Book not found or you don't have access"));
        bookRepository.delete(book);
    }
}
