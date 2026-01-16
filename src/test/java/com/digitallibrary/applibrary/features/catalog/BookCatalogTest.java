package com.digitallibrary.applibrary.features.catalog;

import com.digitallibrary.applibrary.TestDataFactory;
import com.digitallibrary.applibrary.domain.model.Book;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class BookCatalogTest {

    @Test
    void addBook_shouldIncreaseSize_andBeRetrievable() {
        BookCatalog catalog = new BookCatalog(2);

        catalog.addBook(TestDataFactory.bookCleanCode());
        assertEquals(1, catalog.size());

        Book b = catalog.getAt(0);
        assertEquals("Clean Code", b.getTitle());
        assertEquals("9780132350884", b.getIsbn());
    }

    @Test
    void addBook_duplicateIsbn_shouldThrow() {
        BookCatalog catalog = new BookCatalog(2);
        catalog.addBook(TestDataFactory.bookCleanCode());

        Book duplicate = new Book("Clean Code 2", "Someone", "9780132350884", 2009, "Software");
        assertThrows(IllegalStateException.class, () -> catalog.addBook(duplicate));
    }

    @Test
    void removeBookByIsbn_existing_shouldReturnTrue_andShiftArray() {
        BookCatalog catalog = TestDataFactory.sampleCatalog();
        int before = catalog.size();

        boolean removed = catalog.removeBookByIsbn("9780134685991"); // Effective Java
        assertTrue(removed);
        assertEquals(before - 1, catalog.size());

        // Vérifie qu'il n'existe plus
        assertEquals(-1, catalog.indexOfIsbn("9780134685991"));
    }

    @Test
    void removeBookByIsbn_missing_shouldReturnFalse() {
        BookCatalog catalog = TestDataFactory.sampleCatalog();
        assertFalse(catalog.removeBookByIsbn("0000000000"));
    }

    @Test
    void updateBook_replaceObject_shouldWork() {
        BookCatalog catalog = TestDataFactory.sampleCatalog();

        Book updated = new Book("Clean Code (Updated)", "Robert C. Martin", "9780132350884", 2008, "Software");
        boolean ok = catalog.updateBook(updated);

        assertTrue(ok);
        Book fetched = catalog.getAt(catalog.indexOfIsbn("9780132350884"));
        assertEquals("Clean Code (Updated)", fetched.getTitle());
    }

    @Test
    void updateBookFields_partialUpdate_shouldOnlyChangeProvidedFields() {
        BookCatalog catalog = TestDataFactory.sampleCatalog();

        boolean ok = catalog.updateBookFields(
                "9780132350884",
                "Clean Code (2nd printing)",
                null,
                null,
                null
        );

        assertTrue(ok);
        Book fetched = catalog.getAt(catalog.indexOfIsbn("9780132350884"));
        assertEquals("Clean Code (2nd printing)", fetched.getTitle());
        assertEquals("Robert C. Martin", fetched.getAuthor()); // inchangé
    }
}
