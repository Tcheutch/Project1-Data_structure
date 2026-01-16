package com.digitallibrary.applibrary;

import com.digitallibrary.applibrary.domain.model.Book;
import com.digitallibrary.applibrary.features.catalog.BookCatalog;

public final class TestDataFactory {

    private TestDataFactory() {}

    public static Book bookCleanCode() {
        return new Book("Clean Code", "Robert C. Martin", "9780132350884", 2008, "Software");
    }

    public static Book bookEffectiveJava() {
        return new Book("Effective Java", "Joshua Bloch", "9780134685991", 2018, "Software");
    }

    public static Book bookDesignPatterns() {
        return new Book("Design Patterns", "Erich Gamma", "9780201633610", 1994, "Software");
    }

    public static Book bookAlgorithmsSedgewick() {
        return new Book("Algorithms", "Robert Sedgewick", "9780321573513", 2011, "CS");
    }

    public static BookCatalog sampleCatalog() {
    BookCatalog c = new BookCatalog(4);
    c.addBook(bookDesignPatterns());       // 978020...
    c.addBook(bookCleanCode());            // 978013...
    c.addBook(bookAlgorithmsSedgewick());  // 978032...
    c.addBook(bookEffectiveJava());        // 978013...
    return c;
}
}
