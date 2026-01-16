package com.digitallibrary.applibrary.features.sort;

import com.digitallibrary.applibrary.TestDataFactory;
import com.digitallibrary.applibrary.domain.model.Book;
import com.digitallibrary.applibrary.features.catalog.BookCatalog;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class BookSorterTest {

    @Test
    void sortByTitle_quick_shouldOrderAscending() {
        BookCatalog catalog = TestDataFactory.sampleCatalog();
        catalog.sortCatalog(SortField.TITLE, SortAlgorithm.QUICK);

        assertEquals("Algorithms", catalog.getAt(0).getTitle());
        assertEquals("Clean Code", catalog.getAt(1).getTitle());
        assertEquals("Design Patterns", catalog.getAt(2).getTitle());
        assertEquals("Effective Java", catalog.getAt(3).getTitle());
    }

    @Test
    void sortByAuthor_selection_shouldOrderAscending() {
        BookCatalog catalog = TestDataFactory.sampleCatalog();
        catalog.sortCatalog(SortField.AUTHOR, SortAlgorithm.SELECTION);

        // Auteurs attendus (alphabétique)
        assertEquals("Erich Gamma", catalog.getAt(0).getAuthor());
        assertEquals("Joshua Bloch", catalog.getAt(1).getAuthor());
        assertEquals("Robert C. Martin", catalog.getAt(2).getAuthor());
        assertEquals("Robert Sedgewick", catalog.getAt(3).getAuthor());
    }

    @Test
    void sortByYear_bubble_shouldOrderAscending() {
        BookCatalog catalog = TestDataFactory.sampleCatalog();
        catalog.sortCatalog(SortField.PUBLICATION_YEAR, SortAlgorithm.BUBBLE);

        assertEquals(1994, catalog.getAt(0).getPublicationYear()); // Design Patterns
        assertEquals(2008, catalog.getAt(1).getPublicationYear()); // Clean Code
        assertEquals(2011, catalog.getAt(2).getPublicationYear()); // Algorithms
        assertEquals(2018, catalog.getAt(3).getPublicationYear()); // Effective Java
    }

    @Test
    void sort_shouldNotTouchOutsideSize() {
        // On teste implicitement la règle [0..size) : si le code touchait aux null, ça exploserait.
        Book[] raw = new Book[10];
        raw[0] = TestDataFactory.bookEffectiveJava();
        raw[1] = TestDataFactory.bookCleanCode();
        // raw[2..] null

        BookSorter.sort(raw, 2, SortField.TITLE, SortAlgorithm.QUICK);
        assertEquals("Clean Code", raw[0].getTitle());
        assertEquals("Effective Java", raw[1].getTitle());
        assertNull(raw[2]);
    }
}
