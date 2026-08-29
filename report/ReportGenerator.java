package assignment2.report;

import assignment2.analyzer.SalesAnalyzer;
import assignment2.models.SaleRecord;
import assignment2.models.dto.SummaryReport;

import java.util.List;
import java.util.Objects;

/**
 * ReportGenerator is the assembly line for report generation.
 * It coordinates the flow of data from the SalesAnalyzer to the various reporters.
 * 
 * This class:
 * 1. Calls SalesAnalyzer.generateSummaryReport() to get fully populated data
 * 2. Passes the report to both ConsoleReporter and FileReporter
 * 3. Does not format or write anything itself — it just orchestrates
 */
public class ReportGenerator {
    private final SalesAnalyzer analyzer;
    private final ConsoleReporter consoleReporter;
    private final FileReporter fileReporter;

    public ReportGenerator(SalesAnalyzer analyzer) {
        this.analyzer = Objects.requireNonNull(analyzer, "analyzer is required");
        this.consoleReporter = new ConsoleReporter();
        this.fileReporter = new FileReporter();
    }

    /**
     * Generates a complete report from the sales data and coordinates its output.
     * 
     * @param records the list of sales records to analyze
     */
    public void generateReport(List<SaleRecord> records) {
        if (records == null || records.isEmpty()) {
            System.err.println("Warning: No sales records provided for report generation");
            return;
        }

        // Get the summary report from analyzer with all aggregated data
        SummaryReport summaryReport = buildSummaryReport(records);

        // Pass the report to console reporter for terminal output
        consoleReporter.printReport(summaryReport);

        // Pass the report to file reporter for file outputs (CSV and HTML)
        fileReporter.generateReports(summaryReport);
    }

    /**
     * Builds a SummaryReport DTO from the sales records using the analyzer.
     * 
     * @param records the list of sales records to analyze
     * @return a fully populated SummaryReport
     */
    private SummaryReport buildSummaryReport(List<SaleRecord> records) {
        return new SummaryReport.Builder()
                .totalTransactions(records.size())
                .totalSales(records.stream().mapToDouble(SaleRecord::getTotalAmount).sum())
                .totalSalesByRegion(analyzer.getTotalSalesByRegion(records))
                .averageSaleByCategory(analyzer.getAverageSaleByCategory(records))
                .topSalespersons(analyzer.getTopSalespersons(records, 3))
                .bottomSalespersons(analyzer.getBottomSalespersons(records, 3))
                .monthlySalesTrend(analyzer.getMonthlySalesTrend(records))
                .regionContributionPercentage(analyzer.getRegionContributionPercentage(records))
                .topRegion(analyzer.getTopRegion(records).map(e -> e.getKey()).orElse("N/A"))
                .topRegionSales(analyzer.getTopRegion(records).map(e -> e.getValue()).orElse(0.0))
                .statsByCategory(analyzer.getStatsByCategory(records))
                .groupByRegionAndCategory(analyzer.groupByRegionAndCategory(records))
                .build();
    }
}