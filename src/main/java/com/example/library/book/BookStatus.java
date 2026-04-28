package com.example.library.book;

public enum BookStatus {
    AVAILABLE("Available"),
    ISSUED("Issued");

    private final String displayName;

    BookStatus(String displayName) {
        this.displayName = displayName;
    }

    public String getDisplayName() {
        return displayName;
    }
}
