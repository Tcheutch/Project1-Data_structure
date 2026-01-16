package com.digitallibrary.applibrary.features.activity;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

public final class ActivityStack {

    public static final class Activity {
        private final String message;
        private final LocalDateTime at;

        public Activity(String message) {
            if (message == null || message.trim().isEmpty()) {
                throw new IllegalArgumentException("activity message cannot be blank");
            }
            this.message = message.trim();
            this.at = LocalDateTime.now();
        }

        public String getMessage() { return message; }
        public LocalDateTime getAt() { return at; }

        @Override
        public String toString() {
            return "[" + at + "] " + message;
        }
    }

    private static final class Node {
        private final Activity value;
        private Node next;
        private Node(Activity value) { this.value = value; }
    }

    private Node top;
    private int size;
    private final int maxSize;

    public ActivityStack(int maxSize) {
        if (maxSize <= 0) throw new IllegalArgumentException("maxSize must be > 0");
        this.maxSize = maxSize;
    }

    public int size() { return size; }
    public boolean isEmpty() { return size == 0; }

    public void push(String message) {
        Activity a = new Activity(message);
        Node n = new Node(a);
        n.next = top;
        top = n;
        size++;

        if (size > maxSize) {
            trimBottom();
        }
    }

    public Activity pop() {
        if (top == null) return null;
        Activity v = top.value;
        top = top.next;
        size--;
        return v;
    }

    public Activity peek() {
        return (top == null) ? null : top.value;
    }

    public List<Activity> getRecentFirst() {
        List<Activity> out = new ArrayList<>(size);
        Node cur = top;
        while (cur != null) {
            out.add(cur.value);
            cur = cur.next;
        }
        return out;
    }

    private void trimBottom() {
        int toKeep = maxSize;
        Node cur = top;
        for (int i = 1; i < toKeep && cur != null; i++) {
            cur = cur.next;
        }
        if (cur != null && cur.next != null) {
            cur.next = null;
        }
        size = maxSize;
    }
}
