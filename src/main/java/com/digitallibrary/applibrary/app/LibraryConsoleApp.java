package com.digitallibrary.applibrary.app;

import com.digitallibrary.applibrary.domain.model.Book;
import com.digitallibrary.applibrary.features.activity.ActivityStack;
import com.digitallibrary.applibrary.features.catalog.BookCatalog;
import com.digitallibrary.applibrary.features.sort.SortAlgorithm;
import com.digitallibrary.applibrary.features.sort.SortField;
import com.digitallibrary.applibrary.util.ConsoleIO;

public final class LibraryConsoleApp {

    private final BookCatalog catalog;
    private final ActivityStack activities;
    private final ConsoleIO io;

    public LibraryConsoleApp(BookCatalog catalog, ActivityStack activities) {
        if (catalog == null) throw new IllegalArgumentException("catalog cannot be null");
        if (activities == null) throw new IllegalArgumentException("activities cannot be null");
        this.catalog = catalog;
        this.activities = activities;
        this.io = new ConsoleIO();
    }

    public void run() {
        seedSampleDataIfEmpty();

        while (true) {
            printMainMenu();
            int choice = io.readInt("Choix: ");

            switch (choice) {
                case 1 -> sortBooksFlow();
                case 2 -> listBooksFlow();
                case 3 -> showRecentActivitiesFlow();
                case 0 -> {
                    activities.push("Exit application");
                    System.out.println("Au revoir.");
                    return;
                }
                default -> System.out.println("Choix invalide. Réessaie.");
            }
        }
    }

    private void sortBooksFlow() {
        if (catalog.size() == 0) {
            System.out.println("Catalogue vide. Ajoute des livres avant de trier.");
            return;
        }

        System.out.println("\n=== TRI DES LIVRES ===");
        SortField field = chooseSortField();
        SortAlgorithm algo = chooseSortAlgorithm();

        try {
            catalog.sortCatalog(field, algo);
            activities.push("Sort catalog by " + field + " using " + algo);
            System.out.println("\nTri effectué: " + field + " / " + algo);
            printBooksTable();
        } catch (RuntimeException e) {
            System.out.println("Erreur pendant le tri: " + e.getMessage());
            activities.push("Sort failed: " + e.getMessage());
        }
    }

    private void listBooksFlow() {
        System.out.println("\n=== LISTE DES LIVRES ===");
        if (catalog.size() == 0) {
            System.out.println("Catalogue vide.");
            return;
        }
        activities.push("View book list");
        printBooksTable();
    }

    private void showRecentActivitiesFlow() {
        System.out.println("\n=== ACTIVITÉS RÉCENTES ===");
        if (activities.isEmpty()) {
            System.out.println("Aucune activité pour le moment.");
            return;
        }
        for (ActivityStack.Activity a : activities.getRecentFirst()) {
            System.out.println(" * " + a);
        }
    }

    private void printMainMenu() {
        System.out.println("\n==============================");
        System.out.println("  LIBRARY MANAGEMENT (Console)");
        System.out.println("==============================");
        System.out.println("1) Trier les livres");
        System.out.println("2) Afficher les livres");
        System.out.println("3) Voir les activités récentes");
        System.out.println("0) Quitter");
    }

    private SortField chooseSortField() {
        while (true) {
            System.out.println("\nChoisir le critère de tri:");
            System.out.println("1) Titre");
            System.out.println("2) Auteur");
            System.out.println("3) Année de publication");

            int c = io.readInt("Critère: ");
            switch (c) {
                case 1 -> { return SortField.TITLE; }
                case 2 -> { return SortField.AUTHOR; }
                case 3 -> { return SortField.PUBLICATION_YEAR; }
                default -> System.out.println("Choix invalide. Réessaie.");
            }
        }
    }

    private SortAlgorithm chooseSortAlgorithm() {
        while (true) {
            System.out.println("\nChoisir l'algorithme de tri:");
            System.out.println("1) Bubble sort (stable, pédagogique)");
            System.out.println("2) Selection sort (simple)");
            System.out.println("3) Quick sort (rapide)");

            int c = io.readInt("Algo: ");
            switch (c) {
                case 1 -> { return SortAlgorithm.BUBBLE; }
                case 2 -> { return SortAlgorithm.SELECTION; }
                case 3 -> { return SortAlgorithm.QUICK; }
                default -> System.out.println("Choix invalide. Réessaie.");
            }
        }
    }

    private void printBooksTable() {
        System.out.printf("%-3s | %-28s | %-20s | %-13s | %-4s | %-12s%n",
                "#", "Titre", "Auteur", "ISBN", "Ann", "Genre");
        System.out.println("-".repeat(95));

        for (int i = 0; i < catalog.size(); i++) {
            Book b = catalog.getAt(i);
            System.out.printf("%-3d | %-28s | %-20s | %-13s | %-4d | %-12s%n",
                    i + 1,
                    truncate(b.getTitle(), 28),
                    truncate(b.getAuthor(), 20),
                    truncate(b.getIsbn(), 13),
                    b.getPublicationYear(),
                    truncate(b.getGenre(), 12)
            );
        }
    }

    private static String truncate(String s, int max) {
        if (s == null) return "";
        String t = s.trim();
        if (t.length() <= max) return t;
        return t.substring(0, Math.max(0, max - 1)) + "…";
    }

    private void seedSampleDataIfEmpty() {
        if (catalog.size() > 0) return;

        catalog.addBook(new Book("Clean Code", "Robert C. Martin", "9780132350884", 2008, "Software"));
        catalog.addBook(new Book("Effective Java", "Joshua Bloch", "9780134685991", 2018, "Software"));
        catalog.addBook(new Book("Algorithms", "Robert Sedgewick", "9780321573513", 2011, "CS"));
        catalog.addBook(new Book("Design Patterns", "Erich Gamma", "9780201633610", 1994, "Software"));

        activities.push("Seed sample dataset (4 books)");
    }

    public static void main(String[] args) {
        BookCatalog catalog = new BookCatalog(10);
        ActivityStack activities = new ActivityStack(30);
        new LibraryConsoleApp(catalog, activities).run();
    }
}
