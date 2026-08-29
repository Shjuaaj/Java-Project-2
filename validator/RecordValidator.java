package assignment2.validator;

import assignment2.exceptions.InvalidRecordException;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;

public class RecordValidator {
    private static final DateTimeFormatter DATE_FORMAT = DateTimeFormatter.ISO_LOCAL_DATE;

    public static void validate(String row) throws InvalidRecordException {
        if (row == null || row.trim().isEmpty()) {
            throw new InvalidRecordException("CSV row cannot be null or empty");
        }

        String[] columns = row.split(",", -1);
        if (columns.length != 8) {
            throw new InvalidRecordException("Malformed CSV row: expected 8 columns but got " + columns.length);
        }

        String transactionId = columns[0].trim();
        String date = columns[1].trim();
        String region = columns[2].trim();
        String salesperson = columns[3].trim();
        String productCategory = columns[4].trim();
        String quantity = columns[5].trim();
        String unitPrice = columns[6].trim();
        String totalAmount = columns[7].trim();

        if (transactionId.isEmpty()) {
            throw new InvalidRecordException("transactionId is required");
        }
        if (date.isEmpty()) {
            throw new InvalidRecordException("date is required");
        }
        if (region.isEmpty()) {
            throw new InvalidRecordException("region is required");
        }
        if (salesperson.isEmpty()) {
            throw new InvalidRecordException("salesperson is required");
        }
        if (productCategory.isEmpty()) {
            throw new InvalidRecordException("productCategory is required");
        }

        try {
            LocalDate.parse(date, DATE_FORMAT);
        } catch (DateTimeParseException e) {
            throw new InvalidRecordException("date must be in ISO_LOCAL_DATE format (yyyy-MM-dd): " + date, e);
        }

        int parsedQuantity;
        try {
            parsedQuantity = Integer.parseInt(quantity);
        } catch (NumberFormatException e) {
            throw new InvalidRecordException("quantity must be an integer: " + quantity, e);
        }
        if (parsedQuantity < 0) {
            throw new InvalidRecordException("quantity must be non-negative: " + parsedQuantity);
        }

        double parsedUnitPrice;
        try {
            parsedUnitPrice = Double.parseDouble(unitPrice);
        } catch (NumberFormatException e) {
            throw new InvalidRecordException("unitPrice must be a number: " + unitPrice, e);
        }
        if (parsedUnitPrice < 0 || Double.isNaN(parsedUnitPrice) || Double.isInfinite(parsedUnitPrice)) {
            throw new InvalidRecordException("unitPrice must be non-negative finite number: " + parsedUnitPrice);
        }

        double parsedTotalAmount;
        try {
            parsedTotalAmount = Double.parseDouble(totalAmount);
        } catch (NumberFormatException e) {
            throw new InvalidRecordException("totalAmount must be a number: " + totalAmount, e);
        }
        if (Double.isNaN(parsedTotalAmount) || Double.isInfinite(parsedTotalAmount)) {
            throw new InvalidRecordException("totalAmount must be finite: " + parsedTotalAmount);
        }

        double expectedTotal = parsedQuantity * parsedUnitPrice;
        if (Math.abs(parsedTotalAmount - expectedTotal) > 0.0001) {
            throw new InvalidRecordException(String.format("totalAmount mismatch: expected %.2f but found %.2f", expectedTotal, parsedTotalAmount));
        }
    }
}
