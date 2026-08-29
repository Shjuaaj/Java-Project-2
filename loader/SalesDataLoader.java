package assignment2.loader;

import assignment2.models.SaleRecord;
import assignment2.exceptions.DataLoadException;
import assignment2.exceptions.InvalidRecordException;
import assignment2.validator.RecordValidator;

import java.io.BufferedReader;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.NoSuchFileException;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.List;

public class SalesDataLoader {

    private static final String[] EXPECTED_HEADER = {
            "transactionId", "date", "region", "salesperson",
            "productCategory", "quantity", "unitPrice", "totalAmount"
    };

    public List<SaleRecord> load(String csvPath) throws DataLoadException {
        return loadResult(csvPath).validRows();
    }

    public LoadResult loadResult(String csvPath) throws DataLoadException {
        return loadResultFromCsv(Path.of(csvPath));
    }

    public List<SaleRecord> loadFromCsv(Path csvPath) throws DataLoadException {
        return loadResultFromCsv(csvPath).validRows();
    }

    public LoadResult loadResultFromCsv(Path csvPath) throws DataLoadException {
        List<SaleRecord> validRecords = new ArrayList<>();
        List<String> errors = new ArrayList<>();

        try (BufferedReader reader = Files.newBufferedReader(csvPath)) {
            String line = reader.readLine();
            if (line == null) {
                System.out.println("CSV is empty: no data loaded.");
                return new LoadResult(validRecords, errors, 0);
            }

            validateHeader(line);
            int rowNumber = 1; // header row

            while ((line = reader.readLine()) != null) {
                rowNumber++;
                if (line.trim().isEmpty()) {
                    continue;
                }

                try {
                    RecordValidator.validate(line);
                    SaleRecord record = SaleRecord.fromCsv(line);
                    validRecords.add(record);
                } catch (InvalidRecordException e) {
                    errors.add(String.format("Row %d: %s -> %s", rowNumber, line, e.getMessage()));
                    System.err.printf("Skipped invalid CSV row %d: %s ; reason: %s%n", rowNumber, line, e.getMessage());
                } catch (Exception e) {
                    errors.add(String.format("Row %d: %s -> %s", rowNumber, line, e.getMessage()));
                    System.err.printf("Skipped malformed CSV row %d: %s ; reason: %s%n", rowNumber, line, e.getMessage());
                }
            }

            int skipped = errors.size();
            System.out.printf("Loaded %d rows, skipped %d rows.%n", validRecords.size(), skipped);
            return new LoadResult(validRecords, errors, skipped);
        } catch (NoSuchFileException e) {
            throw new DataLoadException("CSV file not found: " + csvPath, e);
        } catch (IOException e) {
            throw new DataLoadException("Error reading CSV file: " + csvPath, e);
        }
    }

    private void validateHeader(String headerLine) throws DataLoadException {
        String[] headerColumns = headerLine.split(",", -1);
        if (headerColumns.length != EXPECTED_HEADER.length) {
            throw new DataLoadException("Invalid CSV header: expected " + EXPECTED_HEADER.length + " columns but got " + headerColumns.length);
        }

        for (int i = 0; i < EXPECTED_HEADER.length; i++) {
            if (!EXPECTED_HEADER[i].equalsIgnoreCase(headerColumns[i].trim())) {
                throw new DataLoadException(String.format("Invalid CSV header at column %d: expected '%s' but got '%s'", i + 1, EXPECTED_HEADER[i], headerColumns[i].trim()));
            }
        }
    }
}

