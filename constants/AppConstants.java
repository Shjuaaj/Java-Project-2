package assignment2.constants;

import java.time.format.DateTimeFormatter;

/**
 * AppConstants is a utility class containing all magic strings and numbers
 * used across the application.
 *
 * This class:
 * - Centralizes all configuration values in one place
 * - Makes it easy to maintain and update constants
 * - Prevents magic strings/numbers scattered throughout the codebase
 * - Ensures consistency across the entire application
 *
 * Dependencies:
 *   Used by: SalesDataLoader, RecordValidator, SalesAnalyzer,
 *            ConsoleReporter, FileReporter, Main
 *
 * Design: Final utility class with private constructor — no instances allowed
 */
public final class AppConstants {

    // Prevent instantiation
    private AppConstants() {
        throw new AssertionError("Cannot instantiate AppConstants");
    }

    // ==================== CSV CONFIGURATION ====================

    /**
     * CSV column header names exactly as they appear in the source file.
     * Order must match the actual CSV column order.
     */
    public static final String[] CSV_HEADERS = {
            "transactionId",
            "date",
            "region",
            "salesperson",
            "productCategory",
            "quantity",
            "unitPrice",
            "totalAmount"
    };

    /**
     * Expected number of columns in the CSV file.
     * Must match CSV_HEADERS.length
     */
    public static final int CSV_COLUMN_COUNT = CSV_HEADERS.length;

    /**
     * Default CSV file path for sales data.
     * Used by Main.java if no other path is provided.
     */
    public static final String DEFAULT_CSV_PATH = "assignment2/resources/sales_data.csv";

    // ==================== DATE & TIME CONFIGURATION ====================

    /**
     * Date format pattern used throughout the application.
     * ISO_LOCAL_DATE format: yyyy-MM-dd
     * Used by: RecordValidator, SaleRecord, SalesAnalyzer
     */
    public static final String DATE_FORMAT_PATTERN = "yyyy-MM-dd";

    /**
     * DateTimeFormatter instance for consistent date parsing and formatting.
     */
    public static final DateTimeFormatter DATE_FORMATTER = DateTimeFormatter.ISO_LOCAL_DATE;

    /**
     * Month format pattern for monthly trend analysis.
     * Format: yyyy-MM
     */
    public static final String MONTH_FORMAT_PATTERN = "yyyy-MM";

    // ==================== VALIDATION CONFIGURATION ====================

    /**
     * Minimum allowed price value for a unit.
     * Used by RecordValidator to ensure data quality.
     */
    public static final double MIN_UNIT_PRICE = 0.0;

    /**
     * Minimum allowed quantity for a transaction.
     * Used by RecordValidator to ensure data quality.
     */
    public static final int MIN_QUANTITY = 0;

    /**
     * Precision threshold for floating-point comparisons.
     * Used to compare calculated total with provided total.
     */
    public static final double FLOATING_POINT_TOLERANCE = 0.0001;

    // ==================== REPORTING CONFIGURATION ====================

    /**
     * Default number of top/bottom items to include in reports.
     * Used by: SalesAnalyzer (getTopSalespersons, getBottomSalespersons)
     *          ReportGenerator, ConsoleReporter
     */
    public static final int DEFAULT_TOP_N = 3;

    /**
     * Output directory for generated reports (CSV and HTML).
     * Created automatically if it doesn't exist.
     * Used by: FileReporter
     */
    public static final String OUTPUT_DIRECTORY = "assignment2/output/reports";

    /**
     * CSV report output filename.
     * Used by: FileReporter
     */
    public static final String CSV_REPORT_FILENAME = "sales_summary.csv";

    /**
     * HTML report output filename.
     * Used by: FileReporter
     */
    public static final String HTML_REPORT_FILENAME = "sales_summary.html";

    // ==================== CONSOLE OUTPUT CONFIGURATION ====================

    /**
     * Console divider for report sections.
     * Used by: ConsoleReporter for visual separation
     */
    public static final String CONSOLE_MAIN_DIVIDER = "====================================================================";

    /**
     * Console section divider (shorter version).
     * Used by: ConsoleReporter for subsection separation
     */
    public static final String CONSOLE_SECTION_DIVIDER = "--------------------------------------------------------------------";

    /**
     * Column width for console formatting.
     * Used by: ConsoleReporter for aligned output
     */
    public static final int CONSOLE_COLUMN_WIDTH = 35;

    // ==================== MESSAGES ====================

    /**
     * Message shown when data loading is complete.
     */
    public static final String MSG_DATA_LOADING_COMPLETE = "== Data loading complete ==";

    /**
     * Message prefix for error messages.
     */
    public static final String MSG_ERROR_PREFIX = "ERROR: ";

    /**
     * Message prefix for warning messages.
     */
    public static final String MSG_WARNING_PREFIX = "WARNING: ";

    // ==================== HELPER METHODS ====================

    /**
     * Gets the CSV column index by header name.
     *
     * @param headerName the name of the column
     * @return the zero-based index of the column
     * @throws IllegalArgumentException if header name not found
     */
    public static int getColumnIndex(String headerName) {
        for (int i = 0; i < CSV_HEADERS.length; i++) {
            if (CSV_HEADERS[i].equals(headerName)) {
                return i;
            }
        }
        throw new IllegalArgumentException("Column not found: " + headerName);
    }

    /**
     * Gets the CSV column header at the specified index.
     *
     * @param index the zero-based column index
     * @return the column header name
     * @throws IndexOutOfBoundsException if index is out of range
     */
    public static String getColumnHeader(int index) {
        if (index < 0 || index >= CSV_HEADERS.length) {
            throw new IndexOutOfBoundsException("Column index out of range: " + index);
        }
        return CSV_HEADERS[index];
    }
}