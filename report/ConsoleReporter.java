package assignment2.report;

import assignment2.models.dto.SummaryReport;
import java.util.Map;
import java.util.Objects;

/**
 * ConsoleReporter handles printing reports to the terminal in a human-readable format.
 * 
 * This class:
 * - Uses String.format() for column alignment
 * - Prints dividers between sections
 * - Uses currency formatting for money values
 * - Produces output suitable for display to evaluators
 */
public class ConsoleReporter {
    private static final String DIVIDER = "====================================================================";
    private static final String SECTION_DIVIDER = "--------------------------------------------------------------------";
    private static final int COLUMN_WIDTH = 35;

    public ConsoleReporter() {
    }

    /**
     * Prints the complete summary report to the console.
     * 
     * @param report the SummaryReport to print
     */
    public void printReport(SummaryReport report) {
        Objects.requireNonNull(report, "report is required");

        printHeader();
        printSummarySection(report);
        printRegionSection(report);
        printCategorySection(report);
        printSalespersonsSection(report);
        printMonthlySalesSection(report);
        printRegionContributionSection(report);
        printTopRegionSection(report);
        printCategoryStatsSection(report);
        printFooter();
    }

    private void printHeader() {
        System.out.println("\n" + DIVIDER);
        System.out.println(String.format("%67s", "SALES SUMMARY REPORT"));
        System.out.println(DIVIDER + "\n");
    }

    private void printSummarySection(SummaryReport report) {
        System.out.println("OVERALL SUMMARY");
        System.out.println(SECTION_DIVIDER);
        System.out.println(String.format("%-" + COLUMN_WIDTH + "s: %,d", "Total Transactions", report.getTotalTransactions()));
        System.out.println(String.format("%-" + COLUMN_WIDTH + "s: $%,.2f", "Total Sales", report.getTotalSales()));
        System.out.println();
    }

    private void printRegionSection(SummaryReport report) {
        System.out.println("TOTAL SALES BY REGION");
        System.out.println(SECTION_DIVIDER);
        report.getTotalSalesByRegion().forEach((region, sales) ->
                System.out.println(String.format("  %-" + (COLUMN_WIDTH - 2) + "s: $%,.2f", region, sales))
        );
        System.out.println();
    }

    private void printCategorySection(SummaryReport report) {
        System.out.println("AVERAGE SALE BY CATEGORY");
        System.out.println(SECTION_DIVIDER);
        report.getAverageSaleByCategory().forEach((category, avgSale) ->
                System.out.println(String.format("  %-" + (COLUMN_WIDTH - 2) + "s: $%,.2f", category, avgSale))
        );
        System.out.println();
    }

    private void printSalespersonsSection(SummaryReport report) {
        System.out.println("TOP 3 SALESPERSONS");
        System.out.println(SECTION_DIVIDER);
        int rank = 1;
        for (Map.Entry<String, Double> entry : report.getTopSalespersons()) {
            System.out.println(String.format("  #%-2d %-" + (COLUMN_WIDTH - 5) + "s: $%,.2f", rank, entry.getKey(), entry.getValue()));
            rank++;
        }
        System.out.println();

        System.out.println("BOTTOM 3 SALESPERSONS");
        System.out.println(SECTION_DIVIDER);
        rank = 1;
        for (Map.Entry<String, Double> entry : report.getBottomSalespersons()) {
            System.out.println(String.format("  #%-2d %-" + (COLUMN_WIDTH - 5) + "s: $%,.2f", rank, entry.getKey(), entry.getValue()));
            rank++;
        }
        System.out.println();
    }

    private void printMonthlySalesSection(SummaryReport report) {
        System.out.println("MONTHLY SALES TREND");
        System.out.println(SECTION_DIVIDER);
        System.out.println(String.format("  %-25s | %-15s", "Month", "Total Sales"));
        System.out.println("  " + "-".repeat(43));
        
        report.getMonthlySalesTrend().forEach((month, sales) ->
                System.out.println(String.format("  %-25s | $%,-15.2f", month, sales))
        );
        System.out.println();
    }

    private void printRegionContributionSection(SummaryReport report) {
        System.out.println("REGION CONTRIBUTION PERCENTAGE");
        System.out.println(SECTION_DIVIDER);
        report.getRegionContributionPercentage().forEach((region, percentage) ->
                System.out.println(String.format("  %-" + (COLUMN_WIDTH - 2) + "s: %6.2f%%", region, percentage))
        );
        System.out.println();
    }

    private void printTopRegionSection(SummaryReport report) {
        System.out.println("TOP PERFORMING REGION");
        System.out.println(SECTION_DIVIDER);
        if (report.getTopRegion() != null && !report.getTopRegion().equals("N/A")) {
            System.out.println(String.format("  %-" + (COLUMN_WIDTH - 2) + "s: $%,.2f", report.getTopRegion(), report.getTopRegionSales()));
        } else {
            System.out.println("  N/A");
        }
        System.out.println();
    }

    private void printCategoryStatsSection(SummaryReport report) {
        System.out.println("STATISTICS BY CATEGORY");
        System.out.println(SECTION_DIVIDER);
        System.out.println(String.format("  %-15s | %8s | %10s | %10s | %10s",
                "Category", "Count", "Min", "Average", "Max"));
        System.out.println("  " + "-".repeat(68));

        report.getStatsByCategory().forEach((category, stats) -> {
            System.out.println(String.format("  %-15s | %8d | $%9.2f | $%9.2f | $%9.2f",
                    category, stats.getCount(), stats.getMin(), stats.getAverage(), stats.getMax()));
        });
        System.out.println();
    }

    private void printFooter() {
        System.out.println(DIVIDER);
        System.out.println("Report generated successfully!\n");
    }
}