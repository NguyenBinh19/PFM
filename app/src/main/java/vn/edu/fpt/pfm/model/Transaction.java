package vn.edu.fpt.pfm.model;

import java.time.LocalDate;
import java.time.LocalDateTime;

public class Transaction {
    private String category;
    private int amount;
    private String description;

    private LocalDateTime processingPeriod;

    public LocalDateTime getProcessingPeriod() {
        return processingPeriod;
    }

    public void setProcessingPeriod(LocalDateTime processingPeriod) {
        this.processingPeriod = processingPeriod;
    }

    public Transaction(String category, int amount, String description, LocalDateTime processingPeriod) {
        this.category = category;
        this.amount = amount;
        this.description = description;
        this.processingPeriod = processingPeriod;
    }

    // Getter
    public String getCategory() { return category; }
    public int getAmount() { return amount; }
    public String getDescription() { return description; }
}
