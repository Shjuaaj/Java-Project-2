package assignment2.loader;

import assignment2.models.SaleRecord;

import java.util.List;

public record LoadResult(List<SaleRecord> validRows, List<String> errors, int skippedCount) {
    public LoadResult {
        if (validRows == null) {
            throw new NullPointerException("validRows is required");
        }
        if (errors == null) {
            throw new NullPointerException("errors is required");
        }
        if (skippedCount < 0) {
            throw new IllegalArgumentException("skippedCount must be non-negative");
        }
    }

    public int totalRows() {
        return validRows.size() + skippedCount;
    }
}
