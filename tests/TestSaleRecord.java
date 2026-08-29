package assignment2.tests;

import assignment2.models.SaleRecord;

/**
 * Unit tests for SaleRecord class
 * Tests builder pattern, CSV parsing, and data validation
 */
public class TestSaleRecord {

  public static void testBuilderAndFromCsv() {
    System.out.println("Testing: SaleRecord Builder and fromCsv...");
    
    SaleRecord data = SaleRecord.builder()
        .transactionId("TX1000")
        .date(java.time.LocalDate.of(2026, 4, 1))
        .region("North")
        .salesperson("Alice")
        .productCategory("Electronics")
        .quantity(3)
        .unitPrice(100.0)
        .totalAmount(300.0)
        .build();

    assert "TX1000".equals(data.getTransactionId()) : "Transaction ID mismatch";
    assert data.getTotalAmount() == 300.0 : "Total amount mismatch";

    SaleRecord csvData = SaleRecord.fromCsv("TX1001,2026-04-01,North,Alice,Electronics,2,50.0,150.0");
    assert "TX1001".equals(csvData.getTransactionId()) : "CSV Transaction ID mismatch";
    assert Math.abs(csvData.getTotalAmount() - 100.0) < 0.001 : "Should correct total amount";
    
    System.out.println("PASSED: Builder and fromCsv");
  }

  public static void testAutoRecalculateTotalAmount() {
    System.out.println("Testing: Auto-recalculate total amount...");
    
    SaleRecord data = SaleRecord.fromCsv("TX1002,2026-04-02,South,Bob,Office,5,20.0,999.0");
    assert Math.abs(data.getTotalAmount() - 100.0) < 0.0001 : "Total amount should be recalculated to quantity * unitPrice";
    
    System.out.println("PASSED: Auto-recalculate total amount");
  }

  public static void testInvalidCsvThrows() {
    System.out.println("Testing: Invalid CSV throws exception...");
    
    try {
      SaleRecord.fromCsv("bad-format,row");
      assert false : "Should throw exception for malformed CSV";
    } catch (IllegalArgumentException e) {
      System.out.println("Correctly threw exception for bad format");
    }

    try {
      SaleRecord.fromCsv("TX1003,invalid-date,North,Alice,Electronics,2,20.0,40.0");
      assert false : "Should throw exception for invalid date";
    } catch (IllegalArgumentException e) {
      System.out.println("Correctly threw exception for invalid date");
    }
    
    System.out.println("PASSED: Invalid CSV throws exception");
  }

  public static void testToStringContainsFields() {
    System.out.println("Testing: toString contains all fields...");
    
    SaleRecord data = SaleRecord.fromCsv("TX1004,2026-04-03,East,Carol,Furniture,1,500.0,500.0");
    String text = data.toString();
    assert text.contains("TX1004") : "toString should contain transaction ID";
    assert text.contains("East") : "toString should contain region";
    assert text.contains("Carol") : "toString should contain salesperson name";
    
    System.out.println("PASSED: toString contains all fields");
  }

  public static void testGettersReturnCorrectValues() {
    System.out.println("Testing: All getters return correct values...");
    
    SaleRecord data = SaleRecord.fromCsv("TX1005,2026-04-04,West,Diana,Sports,10,75.50,755.0");
    assert "TX1005".equals(data.getTransactionId()) : "getTransactionId failed";
    assert java.time.LocalDate.of(2026, 4, 4).equals(data.getDate()) : "getDate failed";
    assert "West".equals(data.getRegion()) : "getRegion failed";
    assert "Diana".equals(data.getSalesperson()) : "getSalesperson failed";
    assert "Sports".equals(data.getProductCategory()) : "getProductCategory failed";
    assert data.getQuantity() == 10 : "getQuantity failed";
    assert data.getUnitPrice() == 75.50 : "getUnitPrice failed";
    assert Math.abs(data.getTotalAmount() - 755.0) < 0.01 : "getTotalAmount failed";
    
    System.out.println("PASSED: All getters return correct values");
  }

  public static void runAllTests() {
    System.out.println("\n========== TESTING TestSaleRecord ==========\n");
    try {
      testBuilderAndFromCsv();
      testAutoRecalculateTotalAmount();
      testInvalidCsvThrows();
      testToStringContainsFields();
      testGettersReturnCorrectValues();
      System.out.println("\nAll TestSaleRecord tests PASSED!\n");
    } catch (AssertionError e) {
      System.err.println("\nTest FAILED: " + e.getMessage() + "\n");
      e.printStackTrace();
    }
  }
}