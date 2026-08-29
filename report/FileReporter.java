package assignment2.report;

import assignment2.models.dto.SummaryReport;

import java.io.BufferedWriter;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.time.YearMonth;
import java.util.DoubleSummaryStatistics;
import java.util.Map;
import java.util.Objects;

/**
 * FileReporter handles writing reports to files in multiple formats.
 * 
 * This class:
 * - Writes a CSV summary file (useful for Excel and data analysis)
 * - Writes an HTML report file (useful for sharing and viewing in browsers)
 * - Uses BufferedWriter for efficient file output
 * - Uses String.format() for building HTML table markup
 * - Creates the output/reports/ directory if it doesn't exist
 */
public class FileReporter {
    private static final String OUTPUT_DIR = "assignment2/output/reports";
    private static final String CSV_FILENAME = "sales_summary.csv";
    private static final String HTML_FILENAME = "sales_summary.html";

    public FileReporter() {
    }

    /**
     * Generates both CSV and HTML reports from the summary report.
     * 
     * @param report the SummaryReport to write to files
     */
    public void generateReports(SummaryReport report) {
        Objects.requireNonNull(report, "report is required");

        try {
            // Create output directory if it doesn't exist
            createOutputDirectory();

            // Generate CSV report
            generateCsvReport(report);

            // Generate HTML report
            generateHtmlReport(report);

            System.out.println("\nFiles generated successfully:");
            System.out.println("  - " + Paths.get(OUTPUT_DIR, CSV_FILENAME).toAbsolutePath());
            System.out.println("  - " + Paths.get(OUTPUT_DIR, HTML_FILENAME).toAbsolutePath());

        } catch (IOException e) {
            System.err.println("Error generating file reports: " + e.getMessage());
            e.printStackTrace();
        }
    }

    /**
     * Creates the output directory if it doesn't exist.
     * 
     * @throws IOException if directory creation fails
     */
    private void createOutputDirectory() throws IOException {
        Path dirPath = Paths.get(OUTPUT_DIR);
        if (!Files.exists(dirPath)) {
            Files.createDirectories(dirPath);
        }
    }

    /**
     * Generates a CSV format report suitable for Excel and data analysis.
     * 
     * @param report the SummaryReport to write
     * @throws IOException if file writing fails
     */
    private void generateCsvReport(SummaryReport report) throws IOException {
        Path csvPath = Paths.get(OUTPUT_DIR, CSV_FILENAME);

        try (BufferedWriter writer = Files.newBufferedWriter(csvPath)) {
            // Header section
            writer.write("SALES SUMMARY REPORT\n");
            writer.write("Generated Report\n\n");

            // Overall Summary
            writer.write("OVERALL SUMMARY\n");
            writer.write("Metric,Value\n");
            writer.write(String.format("Total Transactions,%d\n", report.getTotalTransactions()));
            writer.write(String.format("Total Sales,$%.2f\n", report.getTotalSales()));
            writer.write("\n");

            // Sales by Region
            writer.write("TOTAL SALES BY REGION\n");
            writer.write("Region,Sales\n");
            for (Map.Entry<String, Double> entry : report.getTotalSalesByRegion().entrySet()) {
                writer.write(String.format("\"%s\",$%.2f\n", entry.getKey(), entry.getValue()));
            }
            writer.write("\n");

            // Average Sale by Category
            writer.write("AVERAGE SALE BY CATEGORY\n");
            writer.write("Category,Average Sale\n");
            for (Map.Entry<String, Double> entry : report.getAverageSaleByCategory().entrySet()) {
                writer.write(String.format("\"%s\",$%.2f\n", entry.getKey(), entry.getValue()));
            }
            writer.write("\n");

            // Top Salespersons
            writer.write("TOP 3 SALESPERSONS\n");
            writer.write("Rank,Salesperson,Total Sales\n");
            int rank = 1;
            for (Map.Entry<String, Double> entry : report.getTopSalespersons()) {
                writer.write(String.format("%d,\"%s\",$%.2f\n", rank, entry.getKey(), entry.getValue()));
                rank++;
            }
            writer.write("\n");

            // Bottom Salespersons
            writer.write("BOTTOM 3 SALESPERSONS\n");
            writer.write("Rank,Salesperson,Total Sales\n");
            rank = 1;
            for (Map.Entry<String, Double> entry : report.getBottomSalespersons()) {
                writer.write(String.format("%d,\"%s\",$%.2f\n", rank, entry.getKey(), entry.getValue()));
                rank++;
            }
            writer.write("\n");

            // Monthly Sales Trend
            writer.write("MONTHLY SALES TREND\n");
            writer.write("Month,Total Sales\n");
            for (Map.Entry<YearMonth, Double> entry : report.getMonthlySalesTrend().entrySet()) {
                writer.write(String.format("%s,$%.2f\n", entry.getKey(), entry.getValue()));
            }
            writer.write("\n");

            // Region Contribution
            writer.write("REGION CONTRIBUTION PERCENTAGE\n");
            writer.write("Region,Percentage\n");
            for (Map.Entry<String, Double> entry : report.getRegionContributionPercentage().entrySet()) {
                writer.write(String.format("\"%s\",%.2f%%\n", entry.getKey(), entry.getValue()));
            }
            writer.write("\n");

            // Top Region
            writer.write("TOP PERFORMING REGION\n");
            writer.write("Region,Total Sales\n");
            if (report.getTopRegion() != null && !report.getTopRegion().equals("N/A")) {
                writer.write(String.format("\"%s\",$%.2f\n", report.getTopRegion(), report.getTopRegionSales()));
            }
            writer.write("\n");

            // Statistics by Category
            writer.write("STATISTICS BY CATEGORY\n");
            writer.write("Category,Count,Min,Average,Max\n");
            for (Map.Entry<String, DoubleSummaryStatistics> entry : report.getStatsByCategory().entrySet()) {
                DoubleSummaryStatistics stats = entry.getValue();
                writer.write(String.format("\"%s\",%d,$%.2f,$%.2f,$%.2f\n",
                        entry.getKey(), stats.getCount(), stats.getMin(), stats.getAverage(), stats.getMax()));
            }
        }
    }

    /**
     * Generates an HTML format report suitable for viewing in web browsers.
     * 
     * @param report the SummaryReport to write
     * @throws IOException if file writing fails
     */
    private void generateHtmlReport(SummaryReport report) throws IOException {
        Path htmlPath = Paths.get(OUTPUT_DIR, HTML_FILENAME);

        try (BufferedWriter writer = Files.newBufferedWriter(htmlPath)) {
            writer.write("<!DOCTYPE html>\n");
            writer.write("<html lang=\"en\">\n");
            writer.write("<head>\n");
            writer.write("    <meta charset=\"UTF-8\">\n");
            writer.write("    <meta name=\"viewport\" content=\"width=device-width, initial-scale=1.0\">\n");
            writer.write("    <title>Sales Summary Report</title>\n");
            writer.write(getHtmlStyles());
            writer.write("</head>\n");
            writer.write("<body>\n");

            writer.write("<div class=\"container\">\n");
            writer.write("    <h1>Sales Summary Report</h1>\n");

            // Overall Summary
            writer.write("    <section>\n");
            writer.write("        <h2>Overall Summary</h2>\n");
            writer.write("        <table class=\"summary-table\">\n");
            writer.write("            <tr><td>Total Transactions</td><td>" + String.format("%,d", report.getTotalTransactions()) + "</td></tr>\n");
            writer.write("            <tr><td>Total Sales</td><td>$" + String.format("%.2f", report.getTotalSales()) + "</td></tr>\n");
            writer.write("        </table>\n");
            writer.write("    </section>\n\n");

            // Sales by Region
            writer.write("    <section>\n");
            writer.write("        <h2>Total Sales by Region</h2>\n");
            writer.write(buildHtmlTable(new String[]{"Region", "Sales"}, report.getTotalSalesByRegion(), true));
            writer.write("    </section>\n\n");

            // Average Sale by Category
            writer.write("    <section>\n");
            writer.write("        <h2>Average Sale by Category</h2>\n");
            writer.write(buildHtmlTable(new String[]{"Category", "Average Sale"}, report.getAverageSaleByCategory(), true));
            writer.write("    </section>\n\n");

            // Top Salespersons
            writer.write("    <section>\n");
            writer.write("        <h2>Top 3 Salespersons</h2>\n");
            writer.write("        <table class=\"data-table\">\n");
            writer.write("            <thead><tr><th>Rank</th><th>Salesperson</th><th>Total Sales</th></tr></thead>\n");
            writer.write("            <tbody>\n");
            int rank = 1;
            for (Map.Entry<String, Double> entry : report.getTopSalespersons()) {
                writer.write(String.format("                <tr><td>%d</td><td>%s</td><td>$%.2f</td></tr>\n",
                        rank, entry.getKey(), entry.getValue()));
                rank++;
            }
            writer.write("            </tbody>\n");
            writer.write("        </table>\n");
            writer.write("    </section>\n\n");

            // Bottom Salespersons
            writer.write("    <section>\n");
            writer.write("        <h2>Bottom 3 Salespersons</h2>\n");
            writer.write("        <table class=\"data-table\">\n");
            writer.write("            <thead><tr><th>Rank</th><th>Salesperson</th><th>Total Sales</th></tr></thead>\n");
            writer.write("            <tbody>\n");
            rank = 1;
            for (Map.Entry<String, Double> entry : report.getBottomSalespersons()) {
                writer.write(String.format("                <tr><td>%d</td><td>%s</td><td>$%.2f</td></tr>\n",
                        rank, entry.getKey(), entry.getValue()));
                rank++;
            }
            writer.write("            </tbody>\n");
            writer.write("        </table>\n");
            writer.write("    </section>\n\n");

            // Monthly Sales Trend
            writer.write("    <section>\n");
            writer.write("        <h2>Monthly Sales Trend</h2>\n");
            writer.write("        <table class=\"data-table\">\n");
            writer.write("            <thead><tr><th>Month</th><th>Total Sales</th></tr></thead>\n");
            writer.write("            <tbody>\n");
            for (Map.Entry<YearMonth, Double> entry : report.getMonthlySalesTrend().entrySet()) {
                writer.write(String.format("                <tr><td>%s</td><td>$%.2f</td></tr>\n",
                        entry.getKey(), entry.getValue()));
            }
            writer.write("            </tbody>\n");
            writer.write("        </table>\n");
            writer.write("    </section>\n\n");

            // Region Contribution
            writer.write("    <section>\n");
            writer.write("        <h2>Region Contribution Percentage</h2>\n");
            writer.write("        <table class=\"data-table\">\n");
            writer.write("            <thead><tr><th>Region</th><th>Percentage</th></tr></thead>\n");
            writer.write("            <tbody>\n");
            for (Map.Entry<String, Double> entry : report.getRegionContributionPercentage().entrySet()) {
                writer.write(String.format("                <tr><td>%s</td><td>%.2f%%</td></tr>\n",
                        entry.getKey(), entry.getValue()));
            }
            writer.write("            </tbody>\n");
            writer.write("        </table>\n");
            writer.write("    </section>\n\n");

            // Top Region
            writer.write("    <section>\n");
            writer.write("        <h2>Top Performing Region</h2>\n");
            writer.write("        <table class=\"summary-table\">\n");
            if (report.getTopRegion() != null && !report.getTopRegion().equals("N/A")) {
                writer.write(String.format("            <tr><td>%s</td><td>$%.2f</td></tr>\n",
                        report.getTopRegion(), report.getTopRegionSales()));
            } else {
                writer.write("            <tr><td colspan=\"2\">No data available</td></tr>\n");
            }
            writer.write("        </table>\n");
            writer.write("    </section>\n\n");

            // Statistics by Category
            writer.write("    <section>\n");
            writer.write("        <h2>Statistics by Category</h2>\n");
            writer.write("        <table class=\"data-table\">\n");
            writer.write("            <thead><tr><th>Category</th><th>Count</th><th>Min</th><th>Average</th><th>Max</th></tr></thead>\n");
            writer.write("            <tbody>\n");
            for (Map.Entry<String, DoubleSummaryStatistics> entry : report.getStatsByCategory().entrySet()) {
                DoubleSummaryStatistics stats = entry.getValue();
                writer.write(String.format("                <tr><td>%s</td><td>%d</td><td>$%.2f</td><td>$%.2f</td><td>$%.2f</td></tr>\n",
                        entry.getKey(), stats.getCount(), stats.getMin(), stats.getAverage(), stats.getMax()));
            }
            writer.write("            </tbody>\n");
            writer.write("        </table>\n");
            writer.write("    </section>\n\n");

            writer.write("</div>\n");
            writer.write("</body>\n");
            writer.write("</html>\n");
        }
    }

    /**
     * Builds an HTML table from a map of data.
     * 
     * @param headers the column headers
     * @param data the data map
     * @param formatAsCurrency whether to format values as currency
     * @return the HTML table markup as a String
     */
    private String buildHtmlTable(String[] headers, Map<String, Double> data, boolean formatAsCurrency) {
        StringBuilder html = new StringBuilder();
        html.append("        <table class=\"data-table\">\n");
        html.append("            <thead><tr>");
        for (String header : headers) {
            html.append("<th>").append(header).append("</th>");
        }
        html.append("</tr></thead>\n");
        html.append("            <tbody>\n");

        for (Map.Entry<String, Double> entry : data.entrySet()) {
            html.append("                <tr><td>").append(entry.getKey()).append("</td><td>");
            if (formatAsCurrency) {
                html.append(String.format("$%.2f", entry.getValue()));
            } else {
                html.append(String.format("%.2f", entry.getValue()));
            }
            html.append("</td></tr>\n");
        }

        html.append("            </tbody>\n");
        html.append("        </table>\n");
        return html.toString();
    }

    /**
     * Returns the CSS styles for the HTML report.
     * 
     * @return the CSS style block
     */
    private String getHtmlStyles() {
        return "    <style>\n" +
                "        body {\n" +
                "            font-family: Arial, sans-serif;\n" +
                "            margin: 20px;\n" +
                "            background-color: #f5f5f5;\n" +
                "        }\n" +
                "        .container {\n" +
                "            max-width: 1200px;\n" +
                "            margin: 0 auto;\n" +
                "            background-color: white;\n" +
                "            padding: 20px;\n" +
                "            border-radius: 8px;\n" +
                "            box-shadow: 0 2px 4px rgba(0, 0, 0, 0.1);\n" +
                "        }\n" +
                "        h1 {\n" +
                "            color: #333;\n" +
                "            text-align: center;\n" +
                "            border-bottom: 3px solid #007bff;\n" +
                "            padding-bottom: 10px;\n" +
                "        }\n" +
                "        h2 {\n" +
                "            color: #007bff;\n" +
                "            margin-top: 30px;\n" +
                "            border-bottom: 2px solid #e0e0e0;\n" +
                "            padding-bottom: 5px;\n" +
                "        }\n" +
                "        section {\n" +
                "            margin-bottom: 30px;\n" +
                "        }\n" +
                "        table {\n" +
                "            width: 100%;\n" +
                "            border-collapse: collapse;\n" +
                "            margin-top: 10px;\n" +
                "        }\n" +
                "        th, td {\n" +
                "            padding: 12px;\n" +
                "            text-align: left;\n" +
                "            border-bottom: 1px solid #ddd;\n" +
                "        }\n" +
                "        th {\n" +
                "            background-color: #007bff;\n" +
                "            color: white;\n" +
                "            font-weight: bold;\n" +
                "        }\n" +
                "        tr:hover {\n" +
                "            background-color: #f9f9f9;\n" +
                "        }\n" +
                "        .summary-table {\n" +
                "            width: 50%;\n" +
                "        }\n" +
                "        .data-table {\n" +
                "            width: 100%;\n" +
                "        }\n" +
                "    </style>\n";
    }
}