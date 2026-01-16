package com.digitallibrary.applibrary.features.borrow;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

public final class BorrowingHistory {

    public static final class BorrowRecord {
        private final String borrower;
        private final LocalDate date;

        public BorrowRecord(String borrower, LocalDate date) {
            if (borrower == null || borrower.trim().isEmpty()) {
                throw new IllegalArgumentException("borrower cannot be blank");
            }
            this.borrower = borrower.trim();
            this.date = (date == null) ? LocalDate.now() : date;
        }

        public String getBorrower() { return borrower; }
        public LocalDate getDate() { return date; }

        @Override
        public String toString() {
            return borrower + " (" + date + ")";
        }
    }

    private static final class Node {
        private final BorrowRecord value;
        private Node next;
        private Node(BorrowRecord value) { this.value = value; }
    }

    private Node head;
    private Node tail;
    private int size;

    public int size() { return size; }
    public boolean isEmpty() { return size == 0; }

    public void addBorrow(String borrower) {
        addBorrow(borrower, LocalDate.now());
    }

    public void addBorrow(String borrower, LocalDate date) {
        BorrowRecord record = new BorrowRecord(borrower, date);
        Node n = new Node(record);

        if (head == null) {
            head = tail = n;
        } else {
            tail.next = n;
            tail = n;
        }
        size++;
    }

    public List<BorrowRecord> getAll() {
        List<BorrowRecord> out = new ArrayList<>(size);
        Node cur = head;
        while (cur != null) {
            out.add(cur.value);
            cur = cur.next;
        }
        return out;
    }

    public BorrowRecord getLast() {
        return (tail == null) ? null : tail.value;
    }
}
