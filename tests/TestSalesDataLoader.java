package assignment2.tests;

import assignment2.filters.SaleFilters;
import assignment2.loader.SalesDataLoader;
import assignment2.models.SaleRecord;
import assignment2.exceptions.DataLoadException;
import assignment2.validator.RecordValidator;

import java.io.IOException;
import java.time.LocalDate;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.List;

/**
 * Unit tests for SalesDataLoader class
 * Tests CSV loading, validation, and error handling
 */
public class TestSalesDataLoader {

  private final SalesDataLoader loader = new SalesDataLoader();

  public void testValidCsvLoads() {
    System.out.println("Testing: Valid CSV loads...");
    
    try {
      List<SaleRecord> records = loader.load("assignment2/resources/sales_data.csv");
      assert !records.isEmpty() : "CSV should load and have records";
      System.out.println("PASSED: Valid CSV loads (" + records.size() + " records)");
    } catch (DataLoadException e) {
      throw new AssertionError("Failed to load valid CSV: " + e.getMessage(), e);
    }
  }

  public void testMalformedRowsSkipped() {
    System.out.println("Testing: Malformed rows skipped...");
    
    try {
      Path temp = Files.createTempFile("malformed-sales", ".csv");
      Files.writeString(temp, "transactionId,date,region,salesperson,productCategory,quantity,unitPrice,totalAmount\n"
          + "T1,2026-04-01,North,Alice,Electronics,1,100.0,100.0\n"
          + "bad-row\n"
          + "T2,2026-04-02,South,Bob,Office,2,50.0,100.0\n");

      List<SaleRecord> records = loader.load(temp.toString());
      assert records.size() == 2 : "Should skip malformed row and load 2 valid rows";
      
      Files.deleteIfExists(temp);
      System.out.println("PASSED: Malformed rows skipped");
    } catch (IOException | DataLoadException e) {
      throw new AssertionError("Malformed row test failed: " + e.getMessage(), e);
    }
  }

  public void testMissingFileThrows() {
    System.out.println("Testing: Missing file throws exception...");
    
    try {
      loader.load("assignment2/resources/no-file.csv");
      assert false : "Should throw exception for missing file";
    } catch (DataLoadException e) {
      System.out.println("PASSED: Missing file throws exception");
    }
  }

  public void testInvalidHeaderThrows() {
    System.out.println("Testing: Invalid header throws exception...");
    
    try {
      Path temp = Files.createTempFile("bad-header-sales", ".csv");
      Files.writeString(temp, "transactionId,date,region,salespersons,productCategory,quantity,unitPrice,totalAmount\n"
          + "T1,2026-04-01,North,Alice,Electronics,1,100.0,100.0\n");

      try {
        loader.load(temp.toString());
        assert false : "Should throw exception for invalid header";
      } catch (DataLoadException e) {
        System.out.println("PASSED: Invalid header throws exception");
      }
      
      Files.deleteIfExists(temp);
    } catch (IOException e) {
      throw new AssertionError("Test setup failed: " + e.getMessage(), e);
    }
  }

  public void testEmptyCsvReturnsEmpty() {
    System.out.println("Testing: Empty CSV returns empty...");
    
    try {
      Path temp = Files.createTempFile("empty-sales", ".csv");
      Files.writeString(temp, "");
      List<SaleRecord> records = loader.load(temp.toString());
      assert records.isEmpty() : "Empty CSV should return empty list";
      
      Files.deleteIfExists(temp);
      System.out.println("PASSED: Empty CSV returns empty");
    } catch (IOException | DataLoadException e) {
      throw new AssertionError("Empty CSV test failed: " + e.getMessage(), e);
    }
  }

  public void testHeaderRowNotIncluded() {
    System.out.println("Testing: Header row not included...");
    
    try {
      List<SaleRecord> records = loader.load("assignment2/resources/sales_data.csv");
      boolean hasHeader = records.stream().anyMatch(r -> "transactionId".equals(r.getTransactionId()));
      assert !hasHeader : "Header row should not be included in data";
      
      System.out.println("PASSED: Header row not included");
    } catch (DataLoadException e) {
      throw new AssertionError("Header check test failed: " + e.getMessage(), e);
    }
  }

  public void testNegativeValuesRejected() {
    System.out.println("Testing: Negative values rejected...");
    
    try {
      Path temp = Files.createTempFile("negative-values", ".csv");
      Files.writeString(temp, "transactionId,date,region,salesperson,productCategory,quantity,unitPrice,totalAmount\n"
          + "T3,2026-04-03,West,Jim,Hardware,-1,100.0,-100.0\n"
          + "T4,2026-04-04,West,Jim,Hardware,1,100.0,100.0\n");

      List<SaleRecord> records = loader.load(temp.toString());
      assert records.size() == 1 : "Should reject record with negative values";
      assert "T4".equals(records.get(0).getTransactionId()) : "Should load only valid record";
      
      Files.deleteIfExists(temp);
      System.out.println("PASSED: Negative values rejected");
    } catch (IOException | DataLoadException e) {
      throw new AssertionError("Negative values test failed: " + e.getMessage(), e);
    }
  }

  public void testLoadResultReturnsDetails() {
    System.out.println("Testing: LoadResult returns details...");
    
    try {
      Path temp = Files.createTempFile("loader-result", ".csv");
      Files.writeString(temp, "transactionId,date,region,salesperson,productCategory,quantity,unitPrice,totalAmount\n"
          + "T1,2026-04-01,North,Alice,Electronics,1,100.0,100.0\n"
          + "invalid-row\n"
          + "T2,2026-04-02,South,Bob,Office,2,50.0,100.0\n");

      var result = loader.loadResult(temp.toString());
      assert result.validRows().size() == 2 : "Should have 2 valid rows";
      assert result.skippedCount() == 1 : "Should skip 1 row";
      assert !result.errors().isEmpty() : "Should have error messages";
      assert result.errors().get(0).contains("invalid-row") : "Error should mention invalid row";

      Files.deleteIfExists(temp);
      System.out.println("PASSED: LoadResult returns details");
    } catch (IOException | DataLoadException e) {
      throw new AssertionError("LoadResult test failed: " + e.getMessage(), e);
    }
  }

  public void testRecordValidatorReportsMissingPrice() {
    System.out.println("Testing: RecordValidator reports missing price...");
    
    String badRow = "T1,2026-04-01,North,Alice,Electronics,1,,100.0";
    try {
      RecordValidator.validate(badRow);
      assert false : "Should throw exception for missing price";
    } catch (assignment2.exceptions.InvalidRecordException e) {
      System.out.println("PASSED: RecordValidator reports missing price");
    }
  }

  public void testSaleFiltersByRegionAndRange() {
    System.out.println("Testing: SaleFilters by region and date range...");
    
    try {
      List<SaleRecord> records = loader.load("assignment2/resources/sales_data.csv");
      var predicate = SaleFilters.byRegion("North")
          .and(SaleFilters.byDateRange(LocalDate.of(2024, 1, 1), LocalDate.of(2024, 12, 31)));

      long count = records.stream().filter(predicate).count();
      boolean allNorth = records.stream().filter(predicate).allMatch(r -> "North".equalsIgnoreCase(r.getRegion()));
      assert allNorth : "All filtered records should be from North region";
      
      System.out.println("PASSED: SaleFilters by region and date range (" + count + " records matched)");
    } catch (DataLoadException e) {
      throw new AssertionError("SaleFilters test failed: " + e.getMessage(), e);
    }
  }

  public static void runAllTests() {
    System.out.println("\n========== TESTING TestSalesDataLoader ==========\n");
    TestSalesDataLoader tester = new TestSalesDataLoader();
    try {
      tester.testValidCsvLoads();
      tester.testMalformedRowsSkipped();
      tester.testMissingFileThrows();
      tester.testInvalidHeaderThrows();
      tester.testEmptyCsvReturnsEmpty();
      tester.testHeaderRowNotIncluded();
      tester.testNegativeValuesRejected();
      tester.testLoadResultReturnsDetails();
      tester.testRecordValidatorReportsMissingPrice();
      tester.testSaleFiltersByRegionAndRange();
      System.out.println("\nAll TestSalesDataLoader tests PASSED!\n");
    } catch (AssertionError e) {
      System.err.println("\nTest FAILED: " + e.getMessage() + "\n");
      e.printStackTrace();
    }
  }
}