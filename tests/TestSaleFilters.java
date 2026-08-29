package assignment2.tests;

import assignment2.filters.SaleFilters;
import assignment2.loader.SalesDataLoader;
import assignment2.models.SaleRecord;
import assignment2.exceptions.DataLoadException;

import java.time.LocalDate;
import java.util.List;
import java.util.function.Predicate;

/**
 * Unit tests for SaleFilters class
 * Tests filtering by region, salesperson, date range, and amount range
 */
public class TestSaleFilters {

  public void testFilterByRegion() {
    System.out.println("Testing: Filter by region...");
    
    try {
      SalesDataLoader loader = new SalesDataLoader();
      List<SaleRecord> records = loader.load("assignment2/resources/sales_data.csv");
      
      long northCount = records.stream().filter(SaleFilters.byRegion("North")).count();
      long southCount = records.stream().filter(SaleFilters.byRegion("South")).count();
      
      assert northCount > 0 : "Should have North region records";
      assert southCount > 0 : "Should have South region records";
      assert northCount + southCount < records.size() : "Filters should exclude other regions";
      
      System.out.println("PASSED: Filter by region (North: " + northCount + ", South: " + southCount + ")");
    } catch (DataLoadException e) {
      throw new AssertionError("Filter test failed: " + e.getMessage(), e);
    }
  }

  public void testFilterBySalesperson() {
    System.out.println("Testing: Filter by salesperson...");
    
    try {
      SalesDataLoader loader = new SalesDataLoader();
      List<SaleRecord> records = loader.load("assignment2/resources/sales_data.csv");
      
      long aliceCount = records.stream().filter(SaleFilters.bySalesperson("Alice")).count();
      long bobCount = records.stream().filter(SaleFilters.bySalesperson("Bob")).count();
      
      assert aliceCount > 0 : "Should have Alice's records";
      assert bobCount > 0 : "Should have Bob's records";
      
      boolean onlyAlice = records.stream().filter(SaleFilters.bySalesperson("Alice"))
          .allMatch(r -> "Alice".equals(r.getSalesperson()));
      assert onlyAlice : "All filtered records should be from Alice";
      
      System.out.println("PASSED: Filter by salesperson (Alice: " + aliceCount + ", Bob: " + bobCount + ")");
    } catch (DataLoadException e) {
      throw new AssertionError("Filter test failed: " + e.getMessage(), e);
    }
  }

  public void testFilterByDateRange() {
    System.out.println("Testing: Filter by date range...");
    
    try {
      SalesDataLoader loader = new SalesDataLoader();
      List<SaleRecord> records = loader.load("assignment2/resources/sales_data.csv");
      
      LocalDate start = LocalDate.of(2024, 1, 1);
      LocalDate end = LocalDate.of(2024, 6, 30);
      
      long q1q2Count = records.stream()
          .filter(SaleFilters.byDateRange(start, end))
          .count();
      
      assert q1q2Count > 0 : "Should have records in date range";
      assert q1q2Count < records.size() : "Date range should exclude some records";
      
      boolean allInRange = records.stream()
          .filter(SaleFilters.byDateRange(start, end))
          .allMatch(r -> !r.getDate().isBefore(start) && !r.getDate().isAfter(end));
      assert allInRange : "All filtered records should be within date range";
      
      System.out.println("PASSED: Filter by date range (" + q1q2Count + " records)");
    } catch (DataLoadException e) {
      throw new AssertionError("Filter test failed: " + e.getMessage(), e);
    }
  }

  public void testFilterByMinimumAmount() {
    System.out.println("Testing: Filter by minimum amount...");
    
    try {
      SalesDataLoader loader = new SalesDataLoader();
      List<SaleRecord> records = loader.load("assignment2/resources/sales_data.csv");
      
      double threshold = 1000.0;
      long aboveThreshold = records.stream()
          .filter(SaleFilters.byMinimumTotal(threshold))
          .count();
      
      boolean allAbove = records.stream()
          .filter(SaleFilters.byMinimumTotal(threshold))
          .allMatch(r -> r.getTotalAmount() >= threshold);
      assert allAbove : "All filtered records should be >= " + threshold;
      
      System.out.println("PASSED: Filter by minimum amount (" + aboveThreshold + " records >= $" + threshold + ")");
    } catch (DataLoadException e) {
      throw new AssertionError("Filter test failed: " + e.getMessage(), e);
    }
  }

  public void testCombinedFilters() {
    System.out.println("Testing: Combined filters (AND logic)...");
    
    try {
      SalesDataLoader loader = new SalesDataLoader();
      List<SaleRecord> records = loader.load("assignment2/resources/sales_data.csv");
      
      Predicate<SaleRecord> combined = SaleFilters.byRegion("North")
          .and(SaleFilters.byMinimumTotal(500.0));
      
      long count = records.stream().filter(combined).count();
      
      boolean allMatch = records.stream().filter(combined)
          .allMatch(r -> "North".equalsIgnoreCase(r.getRegion()) && r.getTotalAmount() >= 500.0);
      assert allMatch : "All combined filtered records should match both conditions";
      
      System.out.println("PASSED: Combined filters (" + count + " records match both conditions)");
    } catch (DataLoadException e) {
      throw new AssertionError("Filter test failed: " + e.getMessage(), e);
    }
  }

  public void testFilterWithNoMatches() {
    System.out.println("Testing: Filter with no matches...");
    
    try {
      SalesDataLoader loader = new SalesDataLoader();
      List<SaleRecord> records = loader.load("assignment2/resources/sales_data.csv");
      
      LocalDate futureDate = LocalDate.of(2099, 12, 31);
      long noMatches = records.stream()
          .filter(SaleFilters.byDateRange(futureDate, futureDate))
          .count();
      
      assert noMatches == 0 : "Should have no records in future date";
      
      System.out.println("PASSED: Filter with no matches");
    } catch (DataLoadException e) {
      throw new AssertionError("Filter test failed: " + e.getMessage(), e);
    }
  }

  public void testOrFilters() {
    System.out.println("Testing: OR filter logic...");
    
    try {
      SalesDataLoader loader = new SalesDataLoader();
      List<SaleRecord> records = loader.load("assignment2/resources/sales_data.csv");
      
      Predicate<SaleRecord> northOrSouth = SaleFilters.byRegion("North")
          .or(SaleFilters.byRegion("South"));
      
      long count = records.stream().filter(northOrSouth).count();
      
      boolean allNorthOrSouth = records.stream().filter(northOrSouth)
          .allMatch(r -> "North".equalsIgnoreCase(r.getRegion()) || "South".equalsIgnoreCase(r.getRegion()));
      assert allNorthOrSouth : "All filtered records should be from North or South";
      
      System.out.println("PASSED: OR filter logic (" + count + " records from North or South)");
    } catch (DataLoadException e) {
      throw new AssertionError("Filter test failed: " + e.getMessage(), e);
    }
  }

  public static void runAllTests() {
    System.out.println("\n========== TESTING TestSaleFilters ==========\n");
    TestSaleFilters tester = new TestSaleFilters();
    try {
      tester.testFilterByRegion();
      tester.testFilterBySalesperson();
      tester.testFilterByDateRange();
      tester.testFilterByMinimumAmount();
      tester.testCombinedFilters();
      tester.testFilterWithNoMatches();
      tester.testOrFilters();
      System.out.println("\nAll TestSaleFilters tests PASSED!\n");
    } catch (AssertionError e) {
      System.err.println("\nTest FAILED: " + e.getMessage() + "\n");
      e.printStackTrace();
    }
  }
}