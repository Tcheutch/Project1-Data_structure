package com.digitallibrary.applibrary.features.sort;

import com.digitallibrary.applibrary.domain.model.Book;

import java.util.Comparator;

public final class BookSorter {

    private BookSorter() {}

    public static void sort(Book[] books, int size, SortField field, SortAlgorithm algorithm) {
        if (books == null) throw new IllegalArgumentException("books cannot be null");
        if (size < 0 || size > books.length) throw new IllegalArgumentException("invalid size");
        if (field == null) throw new IllegalArgumentException("field cannot be null");
        if (algorithm == null) throw new IllegalArgumentException("algorithm cannot be null");

        // Garder-fou: on trie uniquement books[0..size) et on exige aucun null dedans.
        for (int i = 0; i < size; i++) {
            if (books[i] == null) {
                throw new IllegalStateException("Catalog contains null inside [0..size). Fix add/remove logic.");
            }
        }

        Comparator<Book> cmp = BookComparators.byField(field);

        switch (algorithm) {
            case BUBBLE -> bubbleSort(books, size, cmp);
            case SELECTION -> selectionSort(books, size, cmp);
            case QUICK -> quickSort(books, 0, size - 1, cmp);
        }
    }

    private static void bubbleSort(Book[] a, int size, Comparator<Book> cmp) {
        boolean swapped;
        for (int i = 0; i < size - 1; i++) {
            swapped = false;
            for (int j = 0; j < size - 1 - i; j++) {
                if (cmp.compare(a[j], a[j + 1]) > 0) {
                    swap(a, j, j + 1);
                    swapped = true;
                }
            }
            if (!swapped) return;
        }
    }

    private static void selectionSort(Book[] a, int size, Comparator<Book> cmp) {
        for (int i = 0; i < size - 1; i++) {
            int minIdx = i;
            for (int j = i + 1; j < size; j++) {
                if (cmp.compare(a[j], a[minIdx]) < 0) {
                    minIdx = j;
                }
            }
            if (minIdx != i) swap(a, i, minIdx);
        }
    }

    private static void quickSort(Book[] a, int low, int high, Comparator<Book> cmp) {
        while (low < high) {
            int p = partition(a, low, high, cmp);

            // Réduction de profondeur récursive (plus solide en pratique)
            if ((p - 1 - low) < (high - (p + 1))) {
                quickSort(a, low, p - 1, cmp);
                low = p + 1;
            } else {
                quickSort(a, p + 1, high, cmp);
                high = p - 1;
            }
        }
    }

    private static int partition(Book[] a, int low, int high, Comparator<Book> cmp) {
        Book pivot = a[high];
        int i = low - 1;

        for (int j = low; j < high; j++) {
            if (cmp.compare(a[j], pivot) <= 0) {
                i++;
                swap(a, i, j);
            }
        }
        swap(a, i + 1, high);
        return i + 1;
    }

    private static void swap(Book[] a, int i, int j) {
        Book tmp = a[i];
        a[i] = a[j];
        a[j] = tmp;
    }
}
