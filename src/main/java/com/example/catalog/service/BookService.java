package com.example.catalog.service;

import com.example.catalog.dto.BookRequestDTO;
import com.example.catalog.dto.BookResponseDTO;
import com.example.catalog.model.Book;
import org.springframework.stereotype.Service;

import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.atomic.AtomicLong;

@Service
public class BookService {

    private final Map<Long, Book> books = new LinkedHashMap<>();
    private final AtomicLong idGenerator = new AtomicLong(1);

    public List<BookResponseDTO> list() {
        return books.values().stream().map(this::toResponseDTO).toList();
    }

    public BookResponseDTO get(Long id) {
        Book book = books.get(id);
        if (book == null) {
            throw new BookNotFoundException("Book with id " + id + " not found");
        }
        return toResponseDTO(book);
    }

    public BookResponseDTO create(BookRequestDTO request) {
        validateRequest(request);
        long id = idGenerator.getAndIncrement();
        Book book = new Book(id, request.isbn(), request.title(), request.author(), request.year());
        books.put(id, book);
        return toResponseDTO(book);
    }

    public BookResponseDTO update(Long id, BookRequestDTO request) {
        if (!books.containsKey(id)) {
            throw new BookNotFoundException("Book with id " + id + " not found");
        }
        validateRequest(request);
        Book book = new Book(id, request.isbn(), request.title(), request.author(), request.year());
        books.put(id, book);
        return toResponseDTO(book);
    }

    public void delete(Long id) {
        if (!books.containsKey(id)) {
            throw new BookNotFoundException("Book with id " + id + " not found");
        }
        books.remove(id);
    }
    
    private void validateRequest(BookRequestDTO request) {
        if (request == null || request.isbn() == null || request.title() == null || request.author() == null) {
            throw new InvalidBookException("Book fields cannot be null");
        }
    }

    private BookResponseDTO toResponseDTO(Book book) {
        if (book == null) return null;
        return new BookResponseDTO(book.getId(), book.getIsbn(), book.getTitle(), book.getAuthor(), book.getYear());
    }
}