package com.digitallibrary.applibrary.features.search;

import com.digitallibrary.applibrary.domain.model.Book;

import java.util.ArrayList;
import java.util.List;

public final class BookSearch {

    private BookSearch() {}

    public static Book linearSearchFirst(Book[] books, int size, SearchField field, String query) {
        if (books == null) throw new IllegalArgumentException("books cannot be null");
        if (size < 0 || size > books.length) throw new IllegalArgumentException("invalid size");
        if (field == null) throw new IllegalArgumentException("field cannot be null");

        String q = normalizeQuery(query);

        for (int i = 0; i < size; i++) {
            Book b = books[i];
            if (b == null) continue;
            if (fieldValue(b, field).equalsIgnoreCase(q)) {
                return b;
            }
        }
        return null;
    }

    public static List<Book> linearSearchAll(Book[] books, int size, SearchField field, String query) {
        if (books == null) throw new IllegalArgumentException("books cannot be null");
        if (size < 0 || size > books.length) throw new IllegalArgumentException("invalid size");
        if (field == null) throw new IllegalArgumentException("field cannot be null");

        String q = normalizeQuery(query);

        List<Book> results = new ArrayList<>();
        for (int i = 0; i < size; i++) {
            Book b = books[i];
            if (b == null) continue;
            if (fieldValue(b, field).equalsIgnoreCase(q)) {
                results.add(b);
            }
        }
        return results;
    }

    // Précondition: books[0..size) trié selon "field"
    public static Book binarySearch(Book[] books, int size, SearchField field, String query) {
        if (books == null) throw new IllegalArgumentException("books cannot be null");
        if (size < 0 || size > books.length) throw new IllegalArgumentException("invalid size");
        if (field == null) throw new IllegalArgumentException("field cannot be null");

        String q = normalizeQuery(query);

        int low = 0;
        int high = size - 1;

        while (low <= high) {
            int mid = low + ((high - low) / 2);
            Book midBook = books[mid];

            if (midBook == null) {
                // Devrait être impossible si le catalogue est bien géré.
                high = mid - 1;
                continue;
            }

            int cmp = compareField(midBook, field, q);

            if (cmp == 0) return midBook;
            if (cmp < 0) low = mid + 1;
            else high = mid - 1;
        }

        return null;
    }

    public static boolean isSorted(Book[] books, int size, SearchField field) {
        if (books == null) throw new IllegalArgumentException("books cannot be null");
        if (size < 0 || size > books.length) throw new IllegalArgumentException("invalid size");
        if (field == null) throw new IllegalArgumentException("field cannot be null");

        for (int i = 1; i < size; i++) {
            Book prev = books[i - 1];
            Book curr = books[i];
            if (prev == null || curr == null) return false;

            String a = fieldValue(prev, field);
            String b = fieldValue(curr, field);

            if (a.compareToIgnoreCase(b) > 0) return false;
        }
        return true;
    }

    private static String normalizeQuery(String query) {
        if (query == null || query.trim().isEmpty()) {
            throw new IllegalArgumentException("query cannot be null/blank");
        }
        return query.trim();
    }

    private static String fieldValue(Book b, SearchField field) {
        return switch (field) {
            case TITLE -> b.getTitle();
            case AUTHOR -> b.getAuthor();
            case ISBN -> b.getIsbn();
        };
    }

    private static int compareField(Book book, SearchField field, String query) {
        String left = fieldValue(book, field);
        return left.compareToIgnoreCase(query);
    }
}
