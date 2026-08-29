package assignment2.models;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;
import java.util.Objects;

public final class SaleRecord {
    private static final DateTimeFormatter DATE_FORMAT = DateTimeFormatter.ISO_LOCAL_DATE;

    private final String transactionId;
    private final LocalDate date;
    private final String region;
    private final String salesperson;
    private final String productCategory;
    private final int quantity;
    private final double unitPrice;
    private final double totalAmount;

    private SaleRecord(Builder builder) {
        this.transactionId = Objects.requireNonNull(builder.transactionId, "transactionId is required");
        this.date = Objects.requireNonNull(builder.date, "date is required");
        this.region = Objects.requireNonNull(builder.region, "region is required");
        this.salesperson = Objects.requireNonNull(builder.salesperson, "salesperson is required");
        this.productCategory = Objects.requireNonNull(builder.productCategory, "productCategory is required");
        if (builder.quantity < 0) {
            throw new IllegalArgumentException("quantity must be non-negative");
        }
        if (builder.unitPrice < 0) {
            throw new IllegalArgumentException("unitPrice must be non-negative");
        }

        this.quantity = builder.quantity;
        this.unitPrice = builder.unitPrice;

        double expected = this.quantity * this.unitPrice;
        if (Double.isNaN(builder.totalAmount) || Double.isInfinite(builder.totalAmount)) {
            throw new IllegalArgumentException("totalAmount must be finite");
        }

        if (Math.abs(builder.totalAmount - expected) > 0.0001) {
            this.totalAmount = expected;
        } else {
            this.totalAmount = builder.totalAmount;
        }
    }

    public String getTransactionId() {
        return transactionId;
    }

    public LocalDate getDate() {
        return date;
    }

    public String getRegion() {
        return region;
    }

    public String getSalesperson() {
        return salesperson;
    }

    public String getProductCategory() {
        return productCategory;
    }

    public int getQuantity() {
        return quantity;
    }

    public double getUnitPrice() {
        return unitPrice;
    }

    public double getTotalAmount() {
        return totalAmount;
    }

    public static SaleRecord fromCsv(String line) {
        if (line == null || line.trim().isEmpty()) {
            throw new IllegalArgumentException("CSV line must not be empty");
        }

        String[] columns = line.split(",", -1);
        if (columns.length != 8) {
            throw new IllegalArgumentException("Malformed CSV line: expected 8 columns but got " + columns.length + " in line: " + line);
        }

        try {
            String transactionId = columns[0].trim();
            LocalDate date = LocalDate.parse(columns[1].trim(), DATE_FORMAT);
            String region = columns[2].trim();
            String salesperson = columns[3].trim();
            String productCategory = columns[4].trim();
            int quantity = Integer.parseInt(columns[5].trim());
            double unitPrice = Double.parseDouble(columns[6].trim());
            double totalAmount = Double.parseDouble(columns[7].trim());

            return new Builder()
                .transactionId(transactionId)
                .date(date)
                .region(region)
                .salesperson(salesperson)
                .productCategory(productCategory)
                .quantity(quantity)
                .unitPrice(unitPrice)
                .totalAmount(totalAmount)
                .build();
        } catch (NumberFormatException | DateTimeParseException e) {
            throw new IllegalArgumentException("Malformed CSV value in line: " + line + " -> " + e.getMessage(), e);
        }
    }

    @Override
    public String toString() {
        return "SaleRecord{" +
                "transactionId='" + transactionId + '\'' +
                ", date=" + date +
                ", region='" + region + '\'' +
                ", salesperson='" + salesperson + '\'' +
                ", productCategory='" + productCategory + '\'' +
                ", quantity=" + quantity +
                ", unitPrice=" + unitPrice +
                ", totalAmount=" + totalAmount +
                '}';
    }

    public static Builder builder() {
        return new Builder();
    }

    public static final class Builder {
        private String transactionId;
        private LocalDate date;
        private String region;
        private String salesperson;
        private String productCategory;
        private int quantity;
        private double unitPrice;
        private double totalAmount;

        private Builder() {
        }

        public Builder transactionId(String transactionId) {
            this.transactionId = transactionId;
            return this;
        }

        public Builder date(LocalDate date) {
            this.date = date;
            return this;
        }

        public Builder region(String region) {
            this.region = region;
            return this;
        }

        public Builder salesperson(String salesperson) {
            this.salesperson = salesperson;
            return this;
        }

        public Builder productCategory(String productCategory) {
            this.productCategory = productCategory;
            return this;
        }

        public Builder quantity(int quantity) {
            this.quantity = quantity;
            return this;
        }

        public Builder unitPrice(double unitPrice) {
            this.unitPrice = unitPrice;
            return this;
        }

        public Builder totalAmount(double totalAmount) {
            this.totalAmount = totalAmount;
            return this;
        }

        public SaleRecord build() {
            return new SaleRecord(this);
        }
    }
}
