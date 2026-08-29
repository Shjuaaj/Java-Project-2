package assignment2.models.dto;

import java.util.Objects;

/**
 * Data Transfer Object representing statistics for a single salesperson.
 */
public class SalesPersonStats {
    private final String salespersonName;
    private final double totalSales;
    private final int transactionCount;
    private final double averageSalePerTransaction;
    private final int rank;

    private SalesPersonStats(Builder builder) {
        this.salespersonName = Objects.requireNonNull(builder.salespersonName, "salespersonName is required");
        if (builder.totalSales < 0) {
            throw new IllegalArgumentException("totalSales must be non-negative");
        }
        if (builder.transactionCount < 0) {
            throw new IllegalArgumentException("transactionCount must be non-negative");
        }
        if (builder.averageSalePerTransaction < 0) {
            throw new IllegalArgumentException("averageSalePerTransaction must be non-negative");
        }
        if (builder.rank < 1) {
            throw new IllegalArgumentException("rank must be positive");
        }

        this.totalSales = builder.totalSales;
        this.transactionCount = builder.transactionCount;
        this.averageSalePerTransaction = builder.averageSalePerTransaction;
        this.rank = builder.rank;
    }

    public String getSalespersonName() {
        return salespersonName;
    }

    public double getTotalSales() {
        return totalSales;
    }

    public int getTransactionCount() {
        return transactionCount;
    }

    public double getAverageSalePerTransaction() {
        return averageSalePerTransaction;
    }

    public int getRank() {
        return rank;
    }

    /**
     * Builder for constructing SalesPersonStats instances.
     */
    public static class Builder {
        private String salespersonName;
        private double totalSales;
        private int transactionCount;
        private double averageSalePerTransaction;
        private int rank;

        public Builder salespersonName(String salespersonName) {
            this.salespersonName = salespersonName;
            return this;
        }

        public Builder totalSales(double totalSales) {
            this.totalSales = totalSales;
            return this;
        }

        public Builder transactionCount(int transactionCount) {
            this.transactionCount = transactionCount;
            return this;
        }

        public Builder averageSalePerTransaction(double averageSalePerTransaction) {
            this.averageSalePerTransaction = averageSalePerTransaction;
            return this;
        }

        public Builder rank(int rank) {
            this.rank = rank;
            return this;
        }

        public SalesPersonStats build() {
            return new SalesPersonStats(this);
        }
    }

    @Override
    public String toString() {
        return "SalesPersonStats{" +
                "salespersonName='" + salespersonName + '\'' +
                ", totalSales=" + totalSales +
                ", transactionCount=" + transactionCount +
                ", averageSalePerTransaction=" + averageSalePerTransaction +
                ", rank=" + rank +
                '}';
    }
}