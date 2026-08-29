package assignment2.tests;

import assignment2.validator.RecordValidator;
import assignment2.exceptions.InvalidRecordException;

/**
 * Unit tests for RecordValidator class
 * Tests CSV row validation, field validation, and error handling
 */
public class TestRecordValidator {

  public void testValidRowPasses() {
    System.out.println("Testing: Valid row passes validation...");
    
    try {
      String validRow = "T1,2024-01-15,North,Alice,Electronics,2,99.99,199.98";
      RecordValidator.validate(validRow);
      System.out.println("PASSED: Valid row passes validation");
    } catch (InvalidRecordException e) {
      throw new AssertionError("Valid row should pass: " + e.getMessage(), e);
    }
  }

  public void testMissingFieldsDetected() {
    System.out.println("Testing: Missing fields detected...");
    
    try {
      String incomplete = "T1,2024-01-15,North,Alice,Electronics";
      RecordValidator.validate(incomplete);
      assert false : "Should throw exception for missing fields";
    } catch (InvalidRecordException e) {
      System.out.println("PASSED: Missing fields detected");
    }
  }

  public void testInvalidDateFormat() {
    System.out.println("Testing: Invalid date format detected...");
    
    try {
      String badDate = "T1,2024/01/15,North,Alice,Electronics,2,99.99,199.98";
      RecordValidator.validate(badDate);
      assert false : "Should throw exception for invalid date format";
    } catch (InvalidRecordException e) {
      System.out.println("PASSED: Invalid date format detected");
    }
  }

  public void testNegativeQuantityRejected() {
    System.out.println("Testing: Negative quantity rejected...");
    
    try {
      String negativeQty = "T1,2024-01-15,North,Alice,Electronics,-2,99.99,-199.98";
      RecordValidator.validate(negativeQty);
      assert false : "Should reject negative quantity";
    } catch (InvalidRecordException e) {
      System.out.println("PASSED: Negative quantity rejected");
    }
  }

  public void testNegativePriceRejected() {
    System.out.println("Testing: Negative price rejected...");
    
    try {
      String negativePrice = "T1,2024-01-15,North,Alice,Electronics,2,-99.99,-199.98";
      RecordValidator.validate(negativePrice);
      assert false : "Should reject negative price";
    } catch (InvalidRecordException e) {
      System.out.println("PASSED: Negative price rejected");
    }
  }

  public void testInvalidTotalAmount() {
    System.out.println("Testing: Invalid total amount detected...");
    
    try {
      String wrongTotal = "T1,2024-01-15,North,Alice,Electronics,2,99.99,300.00";
      RecordValidator.validate(wrongTotal);
      assert false : "Should detect mismatch between calculated and provided total";
    } catch (InvalidRecordException e) {
      System.out.println("PASSED: Invalid total amount detected");
    }
  }

  public void testEmptyTransactionId() {
    System.out.println("Testing: Empty transaction ID rejected...");
    
    try {
      String emptyId = ",2024-01-15,North,Alice,Electronics,2,99.99,199.98";
      RecordValidator.validate(emptyId);
      assert false : "Should reject empty transaction ID";
    } catch (InvalidRecordException e) {
      System.out.println("PASSED: Empty transaction ID rejected");
    }
  }

  public void testInvalidRegion() {
    System.out.println("Testing: Invalid region rejected...");
    
    try {
      String badRegion = "T1,2024-01-15,BadRegion,Alice,Electronics,2,99.99,199.98";
      RecordValidator.validate(badRegion);
      assert false : "Should reject invalid region";
    } catch (InvalidRecordException e) {
      System.out.println("PASSED: Invalid region rejected");
    } catch (AssertionError ae) {
      throw ae;
    }
  }

  public void testInvalidProductCategory() {
    System.out.println("Testing: Invalid product category rejected...");
    
    try {
      String badCategory = "T1,2024-01-15,North,Alice,BadCategory,2,99.99,199.98";
      RecordValidator.validate(badCategory);
      assert false : "Should reject invalid product category";
    } catch (InvalidRecordException e) {
      System.out.println("PASSED: Invalid product category rejected");
    } catch (AssertionError ae) {
      throw ae;
    }
  }

  public void testNonNumericQuantity() {
    System.out.println("Testing: Non-numeric quantity rejected...");
    
    try {
      String nonNumericQty = "T1,2024-01-15,North,Alice,Electronics,abc,99.99,199.98";
      RecordValidator.validate(nonNumericQty);
      assert false : "Should reject non-numeric quantity";
    } catch (InvalidRecordException e) {
      System.out.println("PASSED: Non-numeric quantity rejected");
    }
  }

  public void testNonNumericPrice() {
    System.out.println("Testing: Non-numeric price rejected...");
    
    try {
      String nonNumericPrice = "T1,2024-01-15,North,Alice,Electronics,2,xyz,199.98";
      RecordValidator.validate(nonNumericPrice);
      assert false : "Should reject non-numeric price";
    } catch (InvalidRecordException e) {
      System.out.println("PASSED: Non-numeric price rejected");
    }
  }

  public void testZeroQuantityAccepted() {
    System.out.println("Testing: Zero quantity accepted (edge case)...");
    
    try {
      String zeroQty = "T1,2024-01-15,North,Alice,Electronics,0,99.99,0.00";
      RecordValidator.validate(zeroQty);
      System.out.println("PASSED: Zero quantity accepted");
    } catch (InvalidRecordException e) {
      throw new AssertionError("Zero quantity should be accepted: " + e.getMessage(), e);
    }
  }

  public void testZeroPriceAccepted() {
    System.out.println("Testing: Zero price accepted (edge case)...");
    
    try {
      String zeroPrice = "T1,2024-01-15,North,Alice,Electronics,2,0.00,0.00";
      RecordValidator.validate(zeroPrice);
      System.out.println("PASSED: Zero price accepted");
    } catch (InvalidRecordException e) {
      throw new AssertionError("Zero price should be accepted: " + e.getMessage(), e);
    }
  }

  public void testLargeValues() {
    System.out.println("Testing: Large values accepted...");
    
    try {
      // 100,000 * 99.99 = 9,999,000.00
      String largeValue = "T1,2024-01-15,North,Alice,Electronics,100000,99.99,9999000.00";
      RecordValidator.validate(largeValue);
      System.out.println("PASSED: Large values accepted");
    } catch (InvalidRecordException e) {
      throw new AssertionError("Large values should be accepted: " + e.getMessage(), e);
    }
  }

  public static void runAllTests() {
    System.out.println("\n========== TESTING TestRecordValidator ==========\n");
    TestRecordValidator tester = new TestRecordValidator();
    try {
      tester.testValidRowPasses();
      tester.testMissingFieldsDetected();
      tester.testInvalidDateFormat();
      tester.testNegativeQuantityRejected();
      tester.testNegativePriceRejected();
      tester.testInvalidTotalAmount();
      tester.testEmptyTransactionId();
      tester.testInvalidRegion();
      tester.testInvalidProductCategory();
      tester.testNonNumericQuantity();
      tester.testNonNumericPrice();
      tester.testZeroQuantityAccepted();
      tester.testZeroPriceAccepted();
      tester.testLargeValues();
      System.out.println("\nAll TestRecordValidator tests PASSED!\n");
    } catch (AssertionError e) {
      System.err.println("\nTest FAILED: " + e.getMessage() + "\n");
      e.printStackTrace();
    }
  }
}