package assignment2.models.dto;

import java.time.YearMonth;
import java.util.Objects;

/**
 * Data Transfer Object representing sales data for a specific month.
 */
public class MonthlyTrend {
    private final YearMonth month;
    private final double totalSales;
    private final int transactionCount;
    private final double averageSalePerTransaction;
    private final double growthPercentage;

    private MonthlyTrend(Builder builder) {
        this.month = Objects.requireNonNull(builder.month, "month is required");
        if (builder.totalSales < 0) {
            throw new IllegalArgumentException("totalSales must be non-negative");
        }
        if (builder.transactionCount < 0) {
            throw new IllegalArgumentException("transactionCount must be non-negative");
        }
        if (builder.averageSalePerTransaction < 0) {
            throw new IllegalArgumentException("averageSalePerTransaction must be non-negative");
        }

        this.totalSales = builder.totalSales;
        this.transactionCount = builder.transactionCount;
        this.averageSalePerTransaction = builder.averageSalePerTransaction;
        this.growthPercentage = builder.growthPercentage;
    }

    public YearMonth getMonth() {
        return month;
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

    public double getGrowthPercentage() {
        return growthPercentage;
    }

    /**
     * Builder for constructing MonthlyTrend instances.
     */
    public static class Builder {
        private YearMonth month;
        private double totalSales;
        private int transactionCount;
        private double averageSalePerTransaction;
        private double growthPercentage;

        public Builder month(YearMonth month) {
            this.month = month;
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

        public Builder growthPercentage(double growthPercentage) {
            this.growthPercentage = growthPercentage;
            return this;
        }

        public MonthlyTrend build() {
            return new MonthlyTrend(this);
        }
    }

    @Override
    public String toString() {
        return "MonthlyTrend{" +
                "month=" + month +
                ", totalSales=" + totalSales +
                ", transactionCount=" + transactionCount +
                ", averageSalePerTransaction=" + averageSalePerTransaction +
                ", growthPercentage=" + growthPercentage +
                '}';
    }
}