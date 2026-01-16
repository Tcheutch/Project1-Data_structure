package com.digitallibrary.applibrary.domain.model;

import java.time.Year;
import java.util.Objects;

public final class Book {
    private String title;
    private String author;
    private String isbn; // Identité unique
    private int publicationYear;
    private String genre;

    public Book(String title, String author, String isbn, int publicationYear, String genre) {
        setTitle(title);
        setAuthor(author);
        setIsbn(isbn);
        setPublicationYear(publicationYear);
        setGenre(genre);
    }

    public String getTitle() { return title; }
    public String getAuthor() { return author; }
    public String getIsbn() { return isbn; }
    public int getPublicationYear() { return publicationYear; }
    public String getGenre() { return genre; }

    public void setTitle(String title) {
        this.title = requireNonBlank(title, "title");
    }

    public void setAuthor(String author) {
        this.author = requireNonBlank(author, "author");
    }

    public void setIsbn(String isbn) {
        String cleaned = requireNonBlank(isbn, "isbn").replace("-", "").trim();
        if (cleaned.length() < 10 || cleaned.length() > 13) {
            throw new IllegalArgumentException("isbn must be 10..13 characters (ignoring '-')");
        }
        this.isbn = cleaned;
    }

    public void setPublicationYear(int publicationYear) {
        int currentYear = Year.now().getValue();
        if (publicationYear < 1400 || publicationYear > currentYear + 1) {
            throw new IllegalArgumentException("publicationYear out of range");
        }
        this.publicationYear = publicationYear;
    }

    public void setGenre(String genre) {
        this.genre = requireNonBlank(genre, "genre");
    }

    private static String requireNonBlank(String value, String field) {
        if (value == null || value.trim().isEmpty()) {
            throw new IllegalArgumentException(field + " cannot be null/blank");
        }
        return value.trim();
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof Book)) return false;
        Book other = (Book) o;
        return isbn.equals(other.isbn);
    }

    @Override
    public int hashCode() {
        return Objects.hash(isbn);
    }

    @Override
    public String toString() {
        return "Book{title='" + title + "', author='" + author + "', isbn='" + isbn
                + "', year=" + publicationYear + ", genre='" + genre + "'}";
    }
}
