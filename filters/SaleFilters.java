package assignment2.filters;

import assignment2.models.SaleRecord;

import java.time.LocalDate;
import java.util.Objects;
import java.util.function.Predicate;

public final class SaleFilters {
    private SaleFilters() {
        // utility class
    }

    public static Predicate<SaleRecord> byRegion(String region) {
        Objects.requireNonNull(region, "region cannot be null");
        return record -> record != null && region.equalsIgnoreCase(record.getRegion());
    }

    public static Predicate<SaleRecord> bySalesperson(String salesperson) {
        Objects.requireNonNull(salesperson, "salesperson cannot be null");
        return record -> record != null && salesperson.equalsIgnoreCase(record.getSalesperson());
    }

    public static Predicate<SaleRecord> byProductCategory(String productCategory) {
        Objects.requireNonNull(productCategory, "productCategory cannot be null");
        return record -> record != null && productCategory.equalsIgnoreCase(record.getProductCategory());
    }

    public static Predicate<SaleRecord> byDateRange(LocalDate start, LocalDate end) {
        Objects.requireNonNull(start, "start date cannot be null");
        Objects.requireNonNull(end, "end date cannot be null");
        if (end.isBefore(start)) {
            throw new IllegalArgumentException("end date must be on or after start date");
        }
        return record -> {
            if (record == null || record.getDate() == null) {
                return false;
            }
            return !(record.getDate().isBefore(start) || record.getDate().isAfter(end));
        };
    }

    public static Predicate<SaleRecord> byMinimumTotal(double amount) {
        if (Double.isNaN(amount) || Double.isInfinite(amount) || amount < 0) {
            throw new IllegalArgumentException("minimum amount must be non-negative finite");
        }
        return record -> record != null && record.getTotalAmount() >= amount;
    }

    public static Predicate<SaleRecord> byMaximumTotal(double amount) {
        if (Double.isNaN(amount) || Double.isInfinite(amount) || amount < 0) {
            throw new IllegalArgumentException("maximum amount must be non-negative finite");
        }
        return record -> record != null && record.getTotalAmount() <= amount;
    }
}
