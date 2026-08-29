package assignment2.tests;

import assignment2.analyzer.SalesAnalyzer;
import assignment2.models.SaleRecord;

import java.time.LocalDate;
import java.time.YearMonth;
import java.util.List;
import java.util.Map;

/**
 * Unit tests for SalesAnalyzer class
 * Tests all aggregation and analysis methods with focus on correctness and edge cases
 */
public class TestSalesAnalyzer {

  private static SalesAnalyzer analyzer;
  private static List<SaleRecord> records;

  private static void setup() {
    analyzer = new SalesAnalyzer();
    records = List.of(
        SaleRecord.fromCsv("T1,2026-04-01,North,Alice,Electronics,2,100.0,200.0"),
        SaleRecord.fromCsv("T2,2026-04-02,South,Bob,Office,1,50.0,50.0"),
        SaleRecord.fromCsv("T3,2026-05-01,North,Alice,Electronics,1,300.0,300.0")
    );
  }

  public static void testTotalSalesByRegion() {
    System.out.println("Testing: Total sales by region...");
    setup();
    
    Map<String, Double> totals = analyzer.getTotalSalesByRegion(records);
    assert totals.size() == 2 : "Should have 2 regions";
    assert Math.abs(totals.get("North") - 500.0) < 0.01 : "North total should be 500";
    assert Math.abs(totals.get("South") - 50.0) < 0.01 : "South total should be 50";
    
    System.out.println("PASSED: Total sales by region");
  }

  public static void testAverageSaleByCategory() {
    System.out.println("Testing: Average sale by category...");
    setup();
    
    Map<String, Double> avg = analyzer.getAverageSaleByCategory(records);
    assert avg.size() == 2 : "Should have 2 categories";
    assert Math.abs(avg.get("Electronics") - 250.0) < 0.01 : "Electronics avg should be 250";
    assert Math.abs(avg.get("Office") - 50.0) < 0.01 : "Office avg should be 50";
    
    System.out.println("PASSED: Average sale by category");
  }

  public static void testTopAndBottomSalespersons() {
    System.out.println("Testing: Top and bottom salespersons...");
    setup();
    
    List<Map.Entry<String, Double>> top = analyzer.getTopSalespersons(records, 2);
    assert !top.isEmpty() : "Should have top salespersons";
    assert "Alice".equals(top.get(0).getKey()) : "Alice should be top salesperson";
    assert Math.abs(top.get(0).getValue() - 500.0) < 0.01 : "Alice total should be 500";

    List<Map.Entry<String, Double>> bottom = analyzer.getBottomSalespersons(records, 2);
    assert !bottom.isEmpty() : "Should have bottom salespersons";
    assert "Bob".equals(bottom.get(0).getKey()) : "Bob should be bottom salesperson";
    assert Math.abs(bottom.get(0).getValue() - 50.0) < 0.01 : "Bob total should be 50";
    
    System.out.println("PASSED: Top and bottom salespersons");
  }

  public static void testMonthlySalesTrend() {
    System.out.println("Testing: Monthly sales trend...");
    setup();
    
    Map<YearMonth, Double> trend = analyzer.getMonthlySalesTrend(records);
    assert trend.size() == 2 : "Should have 2 months";
    assert Math.abs(trend.get(YearMonth.of(2026, 4)) - 250.0) < 0.01 : "April should be 250";
    assert Math.abs(trend.get(YearMonth.of(2026, 5)) - 300.0) < 0.01 : "May should be 300";
    
    System.out.println("PASSED: Monthly sales trend");
  }

  public static void testSalesByDateRange() {
    System.out.println("Testing: Sales by date range...");
    setup();
    
    List<SaleRecord> filter = analyzer.getSalesByDateRange(records, 
        LocalDate.of(2026, 4, 1), LocalDate.of(2026, 4, 30));
    assert filter.size() == 2 : "Should have 2 records in April";
    
    System.out.println("PASSED: Sales by date range");
  }

  public static void testStatsByCategory() {
    System.out.println("Testing: Statistics by category...");
    setup();
    
    var stats = analyzer.getStatsByCategory(records);
    assert stats.size() == 2 : "Should have 2 categories";
    assert Math.abs(stats.get("Electronics").getMin() - 200.0) < 0.01 : "Electronics min should be 200";
    assert Math.abs(stats.get("Electronics").getMax() - 300.0) < 0.01 : "Electronics max should be 300";
    assert stats.get("Electronics").getCount() == 2 : "Electronics count should be 2";
    
    System.out.println("PASSED: Statistics by category");
  }

  public static void testRegionContributionPercentage() {
    System.out.println("Testing: Region contribution percentage...");
    setup();
    
    var contributions = analyzer.getRegionContributionPercentage(records);
    double sum = contributions.values().stream().mapToDouble(Double::doubleValue).sum();
    assert Math.abs(sum - 100.0) < 0.01 : "Percentages should sum to 100";
    
    System.out.println("PASSED: Region contribution percentage");
  }

  public static void testWeightedAverageUnitPrice() {
    System.out.println("Testing: Weighted average unit price by category...");
    setup();
    
    Map<String, Double> weighted = analyzer.getWeightedAverageUnitPriceByCategory(records);
    assert weighted.size() >= 1 : "Should have weighted prices";
    assert weighted.get("Electronics") != null : "Should have Electronics weighted price";
    
    System.out.println("PASSED: Weighted average unit price by category");
  }

  public static void testTopRegion() {
    System.out.println("Testing: Top performing region...");
    setup();
    
    var topRegionOpt = analyzer.getTopRegion(records);
    assert topRegionOpt.isPresent() : "Should have a top region";
    assert "North".equals(topRegionOpt.get().getKey()) : "North should be top region with 500 total";
    
    System.out.println("PASSED: Top performing region");
  }

  public static void testGroupByRegionAndCategory() {
    System.out.println("Testing: Group by region and category...");
    setup();
    
    var grouped = analyzer.groupByRegionAndCategory(records);
    assert grouped.size() > 0 : "Should have grouped data";
    
    System.out.println("PASSED: Group by region and category");
  }

  public static void testEmptyInputHandling() {
    System.out.println("Testing: Empty input handling...");
    analyzer = new SalesAnalyzer();
    
    try {
      analyzer.getTotalSalesByRegion(List.of());
      analyzer.getAverageSaleByCategory(List.of());
      analyzer.getTopSalespersons(List.of(), 3);
      analyzer.getBottomSalespersons(List.of(), 3);
      analyzer.getMonthlySalesTrend(List.of());
      analyzer.getSalesByDateRange(List.of(), LocalDate.now(), LocalDate.now());
      analyzer.getStatsByCategory(List.of());
      analyzer.getRegionContributionPercentage(List.of());
      analyzer.getTopRegion(List.of());
      analyzer.groupByRegionAndCategory(List.of());
      
      System.out.println("PASSED: Empty input handling");
    } catch (Exception e) {
      throw new AssertionError("Should not throw exception for empty input: " + e.getMessage());
    }
  }

  public static void testGenerateSummaryReport() {
    System.out.println("Testing: Generate summary report...");
    setup();
    
    String report = analyzer.generateSummaryReport(records);
    assert report != null : "Report should not be null";
    assert !report.isEmpty() : "Report should not be empty";
    assert report.contains("Total Transactions") : "Report should contain transaction summary";
    assert report.contains("Sales Summary Report") : "Report should have title";
    
    System.out.println("PASSED: Generate summary report");
  }

  public static void runAllTests() {
    System.out.println("\n========== TESTING TestSalesAnalyzer ==========\n");
    try {
      testTotalSalesByRegion();
      testAverageSaleByCategory();
      testTopAndBottomSalespersons();
      testMonthlySalesTrend();
      testSalesByDateRange();
      testStatsByCategory();
      testRegionContributionPercentage();
      testWeightedAverageUnitPrice();
      testTopRegion();
      testGroupByRegionAndCategory();
      testEmptyInputHandling();
      testGenerateSummaryReport();
      System.out.println("\nAll TestSalesAnalyzer tests PASSED!\n");
    } catch (AssertionError e) {
      System.err.println("\nTest FAILED: " + e.getMessage() + "\n");
      e.printStackTrace();
    }
  }
}