package com.example.catalog.service;

import com.example.catalog.dto.BookRequestDTO;
import com.example.catalog.dto.BookResponseDTO;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class BookServiceUnitTest {

    private final BookService service = new BookService();

    @Test
    void createsAndRetrievesBookSuccessfully() {
        BookRequestDTO request = new BookRequestDTO("978-X", "TDD Book", "Beck", 2002);
        
        BookResponseDTO created = service.create(request);
        
        assertNotNull(created.id());
        assertEquals("TDD Book", created.title());
        
        BookResponseDTO retrieved = service.get(created.id());
        assertEquals("Beck", retrieved.author());
    }

    @Test
    void gettingNonExistentBookThrowsException() {
        assertThrows(BookNotFoundException.class, () -> service.get(999L));
    }

    @Test
    void invalidBookRequestThrowsException() {
        BookRequestDTO invalidRequest = new BookRequestDTO(null, null, null, 0);
        
        assertThrows(InvalidBookException.class, () -> service.create(invalidRequest));
    }
}
