package com.digitallibrary.applibrary.features.sort;

import com.digitallibrary.applibrary.domain.model.Book;

import java.util.Comparator;

public final class BookComparators {

    private BookComparators() {}

    public static Comparator<Book> byField(SortField field) {
        if (field == null) throw new IllegalArgumentException("field cannot be null");

        return switch (field) {
            case TITLE -> (a, b) -> a.getTitle().compareToIgnoreCase(b.getTitle());
            case AUTHOR -> (a, b) -> a.getAuthor().compareToIgnoreCase(b.getAuthor());
            case PUBLICATION_YEAR -> Comparator.comparingInt(Book::getPublicationYear);
        };
    }
}
