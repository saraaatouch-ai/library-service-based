package com.ensa.libraryservicebased.service;

import com.ensa.libraryservicebased.service.BookService;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import static org.junit.jupiter.api.Assertions.assertTrue;

@SpringBootTest
class LibraryServiceBasedApplicationTests {

    @Autowired
    private BookService bookService;

    @Test
    void testGetBooks() {
        // 1. Appeler l-methode
        int size = bookService.getBooks().size();

        // 2. Vérifier (Assertion) wach l-lista fiha l-ktob
        assertTrue(size > 0, "L-lista dyal l-ktob khassha tkon fiha 3la l-aqal ktab wahed");

        System.out.println("Test passé avec succès! Nombre de livres: " + size);
    }
}