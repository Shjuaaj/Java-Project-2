package assignment2.tests;

import assignment2.loader.SalesDataLoader;
import assignment2.analyzer.SalesAnalyzer;
import assignment2.models.SaleRecord;
import assignment2.exceptions.DataLoadException;

import java.nio.file.Files;
import java.nio.file.Path;
import java.util.List;

/**
 * Integration tests for the entire application
 * Tests end-to-end workflow from loading to reporting
 */
public class TestIntegration {

  public static void testEndToEndWorkflow() {
    System.out.println("Testing: End-to-end workflow...");
    
    try {
      SalesDataLoader loader = new SalesDataLoader();
      SalesAnalyzer analyzer = new SalesAnalyzer();

      List<SaleRecord> records = loader.load("assignment2/resources/sales_data.csv");
      assert !records.isEmpty() : "Records should not be empty";

      String summary = analyzer.generateSummaryReport(records);
      assert summary != null : "Summary should not be null";
      assert summary.contains("Total transactions") : "Summary should contain transaction info";

      Path reportPath = Path.of("assignment2/resources/report.txt");
      assert Files.exists(reportPath) : "Report file should exist";
      try {
        assert Files.size(reportPath) > 0 : "Report file should not be empty";
      } catch (java.io.IOException e) {
        throw new AssertionError("Cannot read report file size", e);
      }

      List<SaleRecord> filtered = records.stream().limit(1).toList();
      var top = analyzer.getTopSalespersons(filtered, 1);
      assert top.size() == 1 : "Should have 1 top salesperson from 1 record";
      
      System.out.println("PASSED: End-to-end workflow");
    } catch (DataLoadException e) {
      throw new AssertionError("Data loading failed: " + e.getMessage(), e);
    }
  }

  public static void testReporterIntegration() {
    System.out.println("Testing: Reporter integration...");
    
    try {
      SalesDataLoader loader = new SalesDataLoader();
      SalesAnalyzer analyzer = new SalesAnalyzer();
      List<SaleRecord> records = loader.load("assignment2/resources/sales_data.csv");

      // Test ReportGenerator exists and can be instantiated
      assignment2.report.ReportGenerator generator = new assignment2.report.ReportGenerator(analyzer);
      assert generator != null : "ReportGenerator should be instantiable";
      
      // Generate report (it will write files)
      generator.generateReport(records);
      
      System.out.println("PASSED: Reporter integration");
    } catch (DataLoadException e) {
      throw new AssertionError("Integration test failed: " + e.getMessage(), e);
    }
  }

  public static void testMultipleDataSetsConsistency() {
    System.out.println("Testing: Multiple data sets consistency...");
    
    try {
      SalesDataLoader loader = new SalesDataLoader();
      SalesAnalyzer analyzer = new SalesAnalyzer();

      // Load the same dataset twice
      List<SaleRecord> records1 = loader.load("assignment2/resources/sales_data.csv");
      List<SaleRecord> records2 = loader.load("assignment2/resources/sales_data.csv");

      // Results should be identical
      assert records1.size() == records2.size() : "Record counts should match";
      
      var totals1 = analyzer.getTotalSalesByRegion(records1);
      var totals2 = analyzer.getTotalSalesByRegion(records2);
      
      assert totals1.keySet().equals(totals2.keySet()) : "Region keys should match";
      totals1.forEach((region, amount) -> {
        assert Math.abs(amount - totals2.get(region)) < 0.01 : "Amounts should match for " + region;
      });
      
      System.out.println("PASSED: Multiple data sets consistency");
    } catch (DataLoadException e) {
      throw new AssertionError("Consistency test failed: " + e.getMessage(), e);
    }
  }

  public static void runAllTests() {
    System.out.println("\n========== TESTING TestIntegration ==========\n");
    try {
      testEndToEndWorkflow();
      testReporterIntegration();
      testMultipleDataSetsConsistency();
      System.out.println("\nAll TestIntegration tests PASSED!\n");
    } catch (AssertionError e) {
      System.err.println("\nTest FAILED: " + e.getMessage() + "\n");
      e.printStackTrace();
    }
  }
}