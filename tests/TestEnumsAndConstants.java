package assignment2.tests;

import assignment2.constants.AppConstants;
import assignment2.enums.ProductCategory;
import assignment2.enums.Region;

/**
 * Unit tests for Enums and Constants
 * Tests Region enum, ProductCategory enum, and AppConstants
 */
public class TestEnumsAndConstants {

  public void testRegionFromStringValidInputs() {
    System.out.println("Testing: Region.fromString with valid inputs...");
    
    assert "NORTH".equals(Region.fromString("North").toString()) : "North should convert to NORTH";
    assert "SOUTH".equals(Region.fromString("SOUTH").toString()) : "SOUTH should convert to SOUTH";
    assert "EAST".equals(Region.fromString("east").toString()) : "east should convert to EAST (case insensitive)";
    assert "WEST".equals(Region.fromString("WeStErN").toString()) : "WeStErN should convert to WEST (case insensitive)";
    assert "CENTRAL".equals(Region.fromString("central").toString()) : "central should convert to CENTRAL";
    
    System.out.println("PASSED: Region.fromString with valid inputs");
  }

  public void testRegionFromStringInvalidInputs() {
    System.out.println("Testing: Region.fromString with invalid inputs...");
    
    try {
      Region.fromString("InvalidRegion");
      assert false : "Should throw exception for invalid region";
    } catch (IllegalArgumentException e) {
      System.out.println("PASSED: Region.fromString rejects invalid inputs");
    }
  }

  public void testRegionIsValid() {
    System.out.println("Testing: Region.isValid...");
    
    assert Region.isValid("North") : "North should be valid";
    assert Region.isValid("SOUTH") : "SOUTH should be valid";
    assert Region.isValid("east") : "east should be valid (case insensitive)";
    assert !Region.isValid("InvalidRegion") : "InvalidRegion should not be valid";
    assert !Region.isValid("") : "Empty string should not be valid";
    assert !Region.isValid(null) : "Null should not be valid";
    
    System.out.println("PASSED: Region.isValid");
  }

  public void testProductCategoryFromString() {
    System.out.println("Testing: ProductCategory.fromString...");
    
    assert "ELECTRONICS".equals(ProductCategory.fromString("Electronics").toString()) : "Electronics should convert";
    assert "CLOTHING".equals(ProductCategory.fromString("CLOTHING").toString()) : "CLOTHING should convert";
    assert "FURNITURE".equals(ProductCategory.fromString("furniture").toString()) : "furniture should convert (case insensitive)";
    assert "FOOD".equals(ProductCategory.fromString("Food").toString()) : "Food should convert";
    assert "SPORTS".equals(ProductCategory.fromString("SPORTS").toString()) : "SPORTS should convert";
    
    System.out.println("PASSED: ProductCategory.fromString");
  }

  public void testProductCategoryInvalidInput() {
    System.out.println("Testing: ProductCategory.fromString with invalid input...");
    
    try {
      ProductCategory.fromString("InvalidCategory");
      assert false : "Should throw exception for invalid category";
    } catch (IllegalArgumentException e) {
      System.out.println("PASSED: ProductCategory rejects invalid inputs");
    }
  }

  public void testProductCategoryIsValid() {
    System.out.println("Testing: ProductCategory.isValid...");
    
    assert ProductCategory.isValid("Electronics") : "Electronics should be valid";
    assert ProductCategory.isValid("clothing") : "clothing should be valid (case insensitive)";
    assert ProductCategory.isValid("FURNITURE") : "FURNITURE should be valid";
    assert !ProductCategory.isValid("InvalidCategory") : "InvalidCategory should not be valid";
    assert !ProductCategory.isValid("") : "Empty string should not be valid";
    
    System.out.println("PASSED: ProductCategory.isValid");
  }

  public void testAppConstantsAvailability() {
    System.out.println("Testing: AppConstants availability...");
    
    assert AppConstants.CSV_HEADERS != null && AppConstants.CSV_HEADERS.length > 0 : "CSV_HEADERS should be defined";
    assert AppConstants.DEFAULT_CSV_PATH != null && !AppConstants.DEFAULT_CSV_PATH.isEmpty() : "DEFAULT_CSV_PATH should be defined";
    assert AppConstants.DATE_FORMATTER != null : "DATE_FORMATTER should be defined";
    assert AppConstants.OUTPUT_DIRECTORY != null && !AppConstants.OUTPUT_DIRECTORY.isEmpty() : "OUTPUT_DIRECTORY should be defined";
    assert AppConstants.CONSOLE_MAIN_DIVIDER != null && !AppConstants.CONSOLE_MAIN_DIVIDER.isEmpty() : "CONSOLE_MAIN_DIVIDER should be defined";
    
    System.out.println("PASSED: AppConstants availability");
  }

  public void testAppConstantValues() {
    System.out.println("Testing: AppConstants values...");
    
    assert AppConstants.CSV_COLUMN_COUNT == 8 : "CSV_COLUMN_COUNT should be 8";
    assert AppConstants.CONSOLE_COLUMN_WIDTH > 0 : "CONSOLE_COLUMN_WIDTH should be positive";
    assert AppConstants.DEFAULT_TOP_N == 3 : "DEFAULT_TOP_N should be 3";
    assert AppConstants.MIN_QUANTITY == 0 : "MIN_QUANTITY should be 0";
    assert AppConstants.MIN_UNIT_PRICE == 0.0 : "MIN_UNIT_PRICE should be 0.0";
    
    System.out.println("PASSED: AppConstants values");
  }

  public void testAllRegionsEnumerated() {
    System.out.println("Testing: All regions enumerated...");
    
    Region[] regions = Region.values();
    assert regions.length == 5 : "Should have exactly 5 regions";
    assert Region.NORTH != null : "NORTH region should exist";
    assert Region.SOUTH != null : "SOUTH region should exist";
    assert Region.EAST != null : "EAST region should exist";
    assert Region.WEST != null : "WEST region should exist";
    assert Region.CENTRAL != null : "CENTRAL region should exist";
    
    System.out.println("PASSED: All regions enumerated");
  }

  public void testAllCategoriesEnumerated() {
    System.out.println("Testing: All categories enumerated...");
    
    ProductCategory[] categories = ProductCategory.values();
    assert categories.length == 5 : "Should have exactly 5 categories";
    assert ProductCategory.ELECTRONICS != null : "ELECTRONICS should exist";
    assert ProductCategory.CLOTHING != null : "CLOTHING should exist";
    assert ProductCategory.FURNITURE != null : "FURNITURE should exist";
    assert ProductCategory.FOOD != null : "FOOD should exist";
    assert ProductCategory.SPORTS != null : "SPORTS should exist";
    
    System.out.println("PASSED: All categories enumerated");
  }

  public static void runAllTests() {
    System.out.println("\n========== TESTING TestEnumsAndConstants ==========\n");
    TestEnumsAndConstants tester = new TestEnumsAndConstants();
    try {
      tester.testRegionFromStringValidInputs();
      tester.testRegionFromStringInvalidInputs();
      tester.testRegionIsValid();
      tester.testProductCategoryFromString();
      tester.testProductCategoryInvalidInput();
      tester.testProductCategoryIsValid();
      tester.testAppConstantsAvailability();
      tester.testAppConstantValues();
      tester.testAllRegionsEnumerated();
      tester.testAllCategoriesEnumerated();
      System.out.println("\nAll TestEnumsAndConstants tests PASSED!\n");
    } catch (AssertionError e) {
      System.err.println("\nTest FAILED: " + e.getMessage() + "\n");
      e.printStackTrace();
    }
  }
}