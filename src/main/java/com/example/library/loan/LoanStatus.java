package com.example.library.loan;

public enum LoanStatus {
    ACTIVE("Active"),
    RETURNED("Returned");

    private final String displayName;

    LoanStatus(String displayName) {
        this.displayName = displayName;
    }

    public String getDisplayName() {
        return displayName;
    }
}
