package com.digitallibrary.applibrary.features.catalog;

import com.digitallibrary.applibrary.domain.model.Book;
import com.digitallibrary.applibrary.features.search.BookSearch;
import com.digitallibrary.applibrary.features.search.SearchField;
import com.digitallibrary.applibrary.features.sort.BookSorter;
import com.digitallibrary.applibrary.features.sort.SortAlgorithm;
import com.digitallibrary.applibrary.features.sort.SortField;

import java.util.Arrays;
import java.util.List;

public final class BookCatalog {
    private Book[] books;
    private int size;

    public BookCatalog(int initialCapacity) {
        if (initialCapacity <= 0) throw new IllegalArgumentException("capacity must be > 0");
        this.books = new Book[initialCapacity];
        this.size = 0;
    }

    public int size() { return size; }

    public Book getAt(int index) {
        if (index < 0 || index >= size) throw new IndexOutOfBoundsException("index out of range");
        return books[index];
    }

    public Book[] snapshot() {
        return Arrays.copyOf(books, size);
    }

    // --- Gestion des livres ---
    public void addBook(Book book) {
        if (book == null) throw new IllegalArgumentException("book cannot be null");
        if (indexOfIsbn(book.getIsbn()) >= 0) {
            throw new IllegalStateException("Duplicate ISBN not allowed: " + book.getIsbn());
        }
        ensureCapacity(size + 1);
        books[size++] = book;
    }

    public boolean removeBookByIsbn(String isbn) {
        int idx = indexOfIsbn(isbn);
        if (idx < 0) return false;

        for (int i = idx; i < size - 1; i++) {
            books[i] = books[i + 1];
        }
        books[size - 1] = null;
        size--;
        return true;
    }

    public boolean updateBook(Book updated) {
        if (updated == null) throw new IllegalArgumentException("updated cannot be null");
        int idx = indexOfIsbn(updated.getIsbn());
        if (idx < 0) return false;
        books[idx] = updated;
        return true;
    }

    public boolean updateBookFields(String isbn, String newTitle, String newAuthor, Integer newPublicationYear, String newGenre) {
        int idx = indexOfIsbn(isbn);
        if (idx < 0) return false;

        Book b = books[idx];
        if (newTitle != null && !newTitle.trim().isEmpty()) b.setTitle(newTitle);
        if (newAuthor != null && !newAuthor.trim().isEmpty()) b.setAuthor(newAuthor);
        if (newPublicationYear != null) b.setPublicationYear(newPublicationYear);
        if (newGenre != null && !newGenre.trim().isEmpty()) b.setGenre(newGenre);

        return true;
    }

    // --- Tri ---
    public void sortCatalog(SortField field, SortAlgorithm algorithm) {
        BookSorter.sort(books, size, field, algorithm);
    }

    // --- Recherche ---
    public Book findLinear(SearchField field, String query) {
        return BookSearch.linearSearchFirst(books, size, field, query);
    }

    public List<Book> findLinearAll(SearchField field, String query) {
        return BookSearch.linearSearchAll(books, size, field, query);
    }

    public Book findBinary(SearchField field, String query) {
        if (!BookSearch.isSorted(books, size, field)) {
            throw new IllegalStateException("Binary search requires catalog sorted by " + field + " first.");
        }
        return BookSearch.binarySearch(books, size, field, query);
    }

    // --- Helpers ---
    public int indexOfIsbn(String isbn) {
        if (isbn == null) return -1;
        String key = isbn.replace("-", "").trim();
        if (key.isEmpty()) return -1;

        for (int i = 0; i < size; i++) {
            if (books[i].getIsbn().equals(key)) return i;
        }
        return -1;
    }

    private void ensureCapacity(int needed) {
        if (needed <= books.length) return;
        int newCap = Math.max(needed, books.length * 2);
        books = Arrays.copyOf(books, newCap);
    }
}
