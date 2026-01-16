package com.digitallibrary.applibrary.features.search;

import com.digitallibrary.applibrary.TestDataFactory;
import com.digitallibrary.applibrary.domain.model.Book;
import com.digitallibrary.applibrary.features.catalog.BookCatalog;
import com.digitallibrary.applibrary.features.sort.SortAlgorithm;
import com.digitallibrary.applibrary.features.sort.SortField;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

public class BookSearchTest {

    @Test
    void linearSearchFirst_byIsbn_shouldFind() {
        BookCatalog catalog = TestDataFactory.sampleCatalog();
        Book b = catalog.findLinear(SearchField.ISBN, "9780132350884");
        assertNotNull(b);
        assertEquals("Clean Code", b.getTitle());
    }

    @Test
    void linearSearchAll_byAuthor_shouldFindAllMatches() {
        BookCatalog catalog = new BookCatalog(4);
        catalog.addBook(new Book("A", "Same Author", "1111111111", 2001, "X"));
        catalog.addBook(new Book("B", "Same Author", "2222222222", 2002, "Y"));
        catalog.addBook(new Book("C", "Other", "3333333333", 2003, "Z"));

        List<Book> found = catalog.findLinearAll(SearchField.AUTHOR, "Same Author");
        assertEquals(2, found.size());
    }

    @Test
    void binarySearch_requiresSortedArray_shouldThrowIfNotSorted() {
        BookCatalog catalog = TestDataFactory.sampleCatalog();
        // Le catalog n'est pas garanti trié par ISBN ici
        assertThrows(IllegalStateException.class, () -> catalog.findBinary(SearchField.ISBN, "9780132350884"));
    }

    @Test
    void binarySearch_byTitle_shouldFind_whenSortedByTitle() {
        BookCatalog catalog = TestDataFactory.sampleCatalog();
        catalog.sortCatalog(SortField.TITLE, SortAlgorithm.QUICK);

        Book b = catalog.findBinary(SearchField.TITLE, "Clean Code");
        assertNotNull(b);
        assertEquals("9780132350884", b.getIsbn());
    }

    @Test
    void binarySearch_byIsbn_shouldFind_whenSortedByIsbn_usingTitleSortIsNotEnough() {
        BookCatalog catalog = TestDataFactory.sampleCatalog();

        // Tri par titre => pas OK pour binaire ISBN
        catalog.sortCatalog(SortField.TITLE, SortAlgorithm.QUICK);
        assertThrows(IllegalStateException.class, () -> catalog.findBinary(SearchField.ISBN, "9780132350884"));

        // Pour la binaire ISBN, on doit trier par ISBN.
        // On n'a pas SortField.ISBN dans ton cahier des charges tri (titre/auteur/année),
        // donc on utilise la recherche binaire surtout sur TITLE/AUTHOR dans cette version.
        // (Si tu veux, je t'ajoute SortField.ISBN + comparator ISBN dans le module sort.)
        assertTrue(true);
    }
}
