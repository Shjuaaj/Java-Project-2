import assignment2.loader.SalesDataLoader;
import assignment2.analyzer.SalesAnalyzer;
import assignment2.models.SaleRecord;
import assignment2.exceptions.DataLoadException;
import assignment2.exceptions.MalformedCsvException;

import java.io.IOException;
import java.nio.file.Paths;
import java.text.NumberFormat;
import java.time.LocalDate;
import java.util.Comparator;
import java.util.List;
import java.util.Locale;
import java.util.Map;

public class Main {
    private static final NumberFormat CURRENCY = NumberFormat.getCurrencyInstance(Locale.US);
    private static final NumberFormat PERCENT = NumberFormat.getPercentInstance(Locale.US);

    public static void main(String[] args) {
        System.out.println("Sales Analytics App startup");

        SalesDataLoader loader = new SalesDataLoader();
        SalesAnalyzer analyzer = new SalesAnalyzer();

        try {
            List<SaleRecord> records = loader.load("assignment2/resources/sales_data.csv");
            System.out.println("== Data loading complete ==");
            System.out.println("Total rows loaded: " + records.size());
            System.out.println();

            printTotalSalesByRegion(analyzer, records);
            printTopSalespersons(analyzer, records, 3);
            printBottomSalespersons(analyzer, records, 3);
            printMonthlyTrend(analyzer, records);
            printCategoryStatistics(analyzer, records);
            printRegionContribution(analyzer, records);
            printGroupByRegionAndCategory(analyzer, records);
            printSalesByDateRange(analyzer, records, LocalDate.now().minusMonths(12), LocalDate.now());

            System.out.println("=== SUMMARY REPORT ===");
            System.out.println(analyzer.generateSummaryReport(records));

        } catch (MalformedCsvException e) {
            System.err.println("Malformed CSV data: " + e.getMessage());
            e.printStackTrace();
        } catch (DataLoadException e) {
            System.err.println("Failed to load sales data: " + e.getMessage());
            e.printStackTrace();
        }
    }

    private static void printTotalSalesByRegion(SalesAnalyzer analyzer, List<SaleRecord> records) {
        System.out.println("=== TOTAL SALES BY REGION ===");
        Map<String, Double> totals = analyzer.getTotalSalesByRegion(records);
        if (totals.isEmpty()) {
            System.out.println("No data available.");
            return;
        }
        totals.forEach((region, value) -> System.out.printf("%s : %s%n", padRight(region, 10), CURRENCY.format(value)));
        System.out.println();
    }

    private static void printTopSalespersons(SalesAnalyzer analyzer, List<SaleRecord> records, int n) {
        System.out.println("=== TOP " + n + " SALESPERSONS ===");
        var top = analyzer.getTopSalespersons(records, n);
        if (top.isEmpty()) {
            System.out.println("No data available.");
            return;
        }
        int rank = 1;
        for (var entry : top) {
            System.out.printf("%d. %s : %s%n", rank++, padRight(entry.getKey(), 10), CURRENCY.format(entry.getValue()));
        }
        System.out.println();
    }

    private static void printBottomSalespersons(SalesAnalyzer analyzer, List<SaleRecord> records, int n) {
        System.out.println("=== BOTTOM " + n + " SALESPERSONS ===");
        var bottom = analyzer.getBottomSalespersons(records, n);
        if (bottom.isEmpty()) {
            System.out.println("No data available.");
            return;
        }
        int rank = 1;
        for (var entry : bottom) {
            System.out.printf("%d. %s : %s%n", rank++, padRight(entry.getKey(), 10), CURRENCY.format(entry.getValue()));
        }
        System.out.println();
    }

    private static void printMonthlyTrend(SalesAnalyzer analyzer, List<SaleRecord> records) {
        System.out.println("=== MONTHLY TREND ===");
        Map<java.time.YearMonth, Double> trend = analyzer.getMonthlySalesTrend(records);
        if (trend.isEmpty()) {
            System.out.println("No data available.");
            return;
        }
        trend.forEach((month, value) -> System.out.printf("%s : %s%n", month, CURRENCY.format(value)));
        System.out.println();
    }

    private static void printCategoryStatistics(SalesAnalyzer analyzer, List<SaleRecord> records) {
        System.out.println("=== CATEGORY STATISTICS ===");
        var stats = analyzer.getStatsByCategory(records);
        if (stats.isEmpty()) {
            System.out.println("No data available.");
            return;
        }
        stats.forEach((category, summary) ->
                System.out.printf("%s : min=%s max=%s avg=%s count=%d%n",
                        padRight(category, 15),
                        CURRENCY.format(summary.getMin()),
                        CURRENCY.format(summary.getMax()),
                        CURRENCY.format(summary.getAverage()),
                        summary.getCount()));
        System.out.println();
    }

    private static void printRegionContribution(SalesAnalyzer analyzer, List<SaleRecord> records) {
        System.out.println("=== REGION CONTRIBUTION ===");
        var contributions = analyzer.getRegionContributionPercentage(records);
        if (contributions.isEmpty()) {
            System.out.println("No data available.");
            return;
        }
        PERCENT.setMinimumFractionDigits(1);
        PERCENT.setMaximumFractionDigits(1);
        contributions.forEach((region, pct) -> System.out.printf("%s : %s%n", padRight(region, 10), PERCENT.format(pct / 100.0)));
        System.out.println();
    }

    private static void printGroupByRegionAndCategory(SalesAnalyzer analyzer, List<SaleRecord> records) {
        System.out.println("=== REGION & CATEGORY BREAKDOWN ===");
        var breakdown = analyzer.groupByRegionAndCategory(records);
        if (breakdown.isEmpty()) {
            System.out.println("No data available.");
            return;
        }
        breakdown.forEach((region, categoryMap) -> {
            System.out.println(region + ":");
            categoryMap.forEach((category, value) ->
                    System.out.printf("  %s: %s%n", padRight(category, 15), CURRENCY.format(value)));
        });
        System.out.println();
    }

    private static void printSalesByDateRange(SalesAnalyzer analyzer, List<SaleRecord> records, LocalDate from, LocalDate to) {
        System.out.println("=== SALES BY DATE RANGE (" + from + " to " + to + ") ===");
        var selected = analyzer.getSalesByDateRange(records, from, to);
        if (selected.isEmpty()) {
            System.out.println("No records in the given date range.");
        } else {
            var sum = selected.stream().mapToDouble(SaleRecord::getTotalAmount).sum();
            System.out.println("Records: " + selected.size() + " | Total: " + CURRENCY.format(sum));
        }
        System.out.println();
    }

    private static String padRight(String text, int width) {
        return String.format("%-" + width + "s", text);
    }
}

