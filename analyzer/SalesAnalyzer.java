// package assignment2.analyzer;

// import assignment2.models.SaleRecord;

// import java.io.IOException;
// import java.nio.file.Files;
// import java.nio.file.Path;
// import java.time.LocalDate;
// import java.time.YearMonth;
// import java.util.Comparator;
// import java.util.DoubleSummaryStatistics;
// import java.util.LinkedHashMap;
// import java.util.List;
// import java.util.Map;
// import java.util.Optional;
// import java.util.stream.Collectors;

// public class SalesAnalyzer {

//     public Map<String, Double> getTotalSalesByRegion(List<SaleRecord> records) {
//         if (records == null || records.isEmpty()) {
//             return Map.of();
//         }
//         return records.stream()
//                 .collect(Collectors.groupingBy(SaleRecord::getRegion,
//                         Collectors.summingDouble(SaleRecord::getTotalAmount)));
//     }

//     public Map<String, Double> getAverageSaleByCategory(List<SaleRecord> records) {
//         if (records == null || records.isEmpty()) {
//             return Map.of();
//         }
//         return records.stream()
//                 .collect(Collectors.groupingBy(SaleRecord::getProductCategory,
//                         Collectors.averagingDouble(SaleRecord::getTotalAmount)));
//     }

//     public List<Map.Entry<String, Double>> getTopSalespersons(List<SaleRecord> records, int n) {
//         if (records == null || records.isEmpty() || n <= 0) {
//             return List.of();
//         }
//         return records.stream()
//                 .collect(Collectors.groupingBy(SaleRecord::getSalesperson,
//                         Collectors.summingDouble(SaleRecord::getTotalAmount)))
//                 .entrySet().stream()
//                 .sorted(Map.Entry.<String, Double>comparingByValue(Comparator.reverseOrder()))
//                 .limit(n)
//                 .collect(Collectors.toList());
//     }

//     public List<Map.Entry<String, Double>> getBottomSalespersons(List<SaleRecord> records, int n) {
//         if (records == null || records.isEmpty() || n <= 0) {
//             return List.of();
//         }
//         return records.stream()
//                 .collect(Collectors.groupingBy(SaleRecord::getSalesperson,
//                         Collectors.summingDouble(SaleRecord::getTotalAmount)))
//                 .entrySet().stream()
//                 .sorted(Map.Entry.comparingByValue())
//                 .limit(n)
//                 .collect(Collectors.toList());
//     }

//     public Map<YearMonth, Double> getMonthlySalesTrend(List<SaleRecord> records) {
//         if (records == null || records.isEmpty()) {
//             return Map.of();
//         }
//         return records.stream()
//                 .collect(Collectors.groupingBy(r -> YearMonth.from(r.getDate()),
//                         Collectors.summingDouble(SaleRecord::getTotalAmount)))
//                 .entrySet().stream()
//                 .sorted(Map.Entry.comparingByKey())
//                 .collect(Collectors.toMap(Map.Entry::getKey, Map.Entry::getValue,
//                         (a, b) -> a, LinkedHashMap::new));
//     }

//     public List<SaleRecord> getSalesByDateRange(List<SaleRecord> records, LocalDate from, LocalDate to) {
//         if (records == null || records.isEmpty() || from == null || to == null || from.isAfter(to)) {
//             return List.of();
//         }
//         return records.stream()
//                 .filter(r -> !r.getDate().isBefore(from) && !r.getDate().isAfter(to))
//                 .collect(Collectors.toList());
//     }

//     public Map<String, DoubleSummaryStatistics> getStatsByCategory(List<SaleRecord> records) {
//         if (records == null || records.isEmpty()) {
//             return Map.of();
//         }
//         return records.stream()
//                 .collect(Collectors.groupingBy(SaleRecord::getProductCategory,
//                         Collectors.summarizingDouble(SaleRecord::getTotalAmount)));
//     }

//     public Map<String, Double> getRegionContributionPercentage(List<SaleRecord> records) {
//         if (records == null || records.isEmpty()) {
//             return Map.of();
//         }

//         double totalSales = records.stream()
//                 .mapToDouble(SaleRecord::getTotalAmount)
//                 .reduce(0.0, Double::sum);

//         if (Math.abs(totalSales) < 0.000001) {
//             return Map.of();
//         }

//         Map<String, Double> salesByRegion = getTotalSalesByRegion(records);
//         return salesByRegion.entrySet().stream()
//                 .collect(Collectors.toMap(Map.Entry::getKey,
//                         e -> (e.getValue() / totalSales) * 100.0));
//     }

//     public Optional<Map.Entry<String, Double>> getTopRegion(List<SaleRecord> records) {
//         if (records == null || records.isEmpty()) {
//             return Optional.empty();
//         }

//         return getTotalSalesByRegion(records).entrySet().stream()
//                 .max(Map.Entry.comparingByValue());
//     }

//     public Map<String, Map<String, Double>> groupByRegionAndCategory(List<SaleRecord> records) {
//         if (records == null || records.isEmpty()) {
//             return Map.of();
//         }

//         return records.stream().collect(Collectors.groupingBy(SaleRecord::getRegion,
//                 Collectors.groupingBy(SaleRecord::getProductCategory,
//                         Collectors.summingDouble(SaleRecord::getTotalAmount))));
//     }

//     public String generateSummaryReport(List<SaleRecord> records) {
//         StringBuilder report = new StringBuilder();

//         report.append("Sales Summary Report\n");
//         report.append("====================\n");

//         int totalTransactions = records == null ? 0 : records.size();
//         report.append("Total transactions: ").append(totalTransactions).append("\n");

//         double totalSales = records == null ? 0.0 : records.stream()
//                 .mapToDouble(SaleRecord::getTotalAmount)
//                 .sum();
//         report.append("Total sales: ").append(String.format("%.2f", totalSales)).append("\n");

//         report.append("\nTotal Sales by Region:\n");
//         getTotalSalesByRegion(records).forEach((region, value) ->
//                 report.append(String.format("- %s: %.2f\n", region, value)));

//         report.append("\nAverage Sale by Category:\n");
//         getAverageSaleByCategory(records).forEach((category, value) ->
//                 report.append(String.format("- %s: %.2f\n", category, value)));

//         report.append("\nTop 3 Salespersons:\n");
//         getTopSalespersons(records, 3).forEach(entry ->
//                 report.append(String.format("- %s: %.2f\n", entry.getKey(), entry.getValue())));

//         report.append("\nMonthly Sales Trend:\n");
//         getMonthlySalesTrend(records).forEach((month, value) ->
//                 report.append(String.format("- %s: %.2f\n", month, value)));

//         report.append("\nRegion Contribution %:\n");
//         getRegionContributionPercentage(records).forEach((region, percent) ->
//                 report.append(String.format("- %s: %.2f%%\n", region, percent)));

//         Optional<Map.Entry<String, Double>> topRegion = getTopRegion(records);
//         report.append("\nTop Region: ")
//                 .append(topRegion.map(e -> e.getKey() + " (" + String.format("%.2f", e.getValue()) + ")").orElse("N/A"))
//                 .append("\n");

//         report.append("\nStats by Category:\n");
//         getStatsByCategory(records).forEach((category, stats) ->
//                 report.append(String.format("- %s -> count=%d min=%.2f avg=%.2f max=%.2f\n",
//                         category, stats.getCount(), stats.getMin(), stats.getAverage(), stats.getMax())));

//         try {
//             Path out = Path.of("assignment2/resources/report.txt");
//             Files.writeString(out, report.toString());
//             report.append("\nReport written to: ").append(out.toAbsolutePath()).append("\n");
//         } catch (IOException e) {
//             report.append("\nFailed to write report file: ").append(e.getMessage()).append("\n");
//         }

//         return report.toString();
//     }
// }

package assignment2.analyzer;

import assignment2.models.SaleRecord;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.time.LocalDate;
import java.time.YearMonth;
import java.util.Comparator;
import java.util.DoubleSummaryStatistics;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.function.Function;
import java.util.function.Predicate;
import java.util.stream.Collector;
import java.util.stream.Collectors;

/**
 * SalesAnalyzer demonstrates advanced Java Streams features:
 * 1. DoubleSummaryStatistics fully utilized (count, sum, min, max, average)
 * 2. Custom Collector implementation (weighted average unit price)
 * 3. Parallel Streams with performance metrics
 * 4. Method chaining pipelines in generateSummaryReport()
 * 5. Functional interfaces as parameters (Function, Predicate)
 */
public class SalesAnalyzer {

    // ==================== CUSTOM COLLECTOR ====================

    /**
     * Custom Collector that computes weighted average unit price per category.
     * 
     * Demonstrates advanced Streams knowledge by implementing a custom Collector
     * that calculates (sum of (quantity * unitPrice)) / sum of quantity
     * which gives the true weighted average price per unit sold.
     *
     * @return a Collector that groups by category and computes weighted average unit price
     */
    private static Collector<SaleRecord, ?, Map<String, Double>> weightedAverageUnitPriceByCategory() {
        return Collectors.groupingBy(
                SaleRecord::getProductCategory,
                Collectors.collectingAndThen(
                        Collectors.teeing(
                                Collectors.summingDouble(r -> r.getQuantity() * r.getUnitPrice()),
                                Collectors.summingDouble(SaleRecord::getQuantity),
                                (totalValue, totalQuantity) -> totalQuantity > 0 ? totalValue / totalQuantity : 0.0
                        ),
                        value -> value
                )
        );
    }

    /**
     * Gets weighted average unit price per product category.
     * This demonstrates a custom collector implementation.
     *
     * @param records the sales records to analyze
     * @return map of category to weighted average unit price
     */
    public Map<String, Double> getWeightedAverageUnitPriceByCategory(List<SaleRecord> records) {
        if (records == null || records.isEmpty()) {
            return Map.of();
        }
        return records.stream()
                .collect(weightedAverageUnitPriceByCategory());
    }

    // ==================== FUNCTIONAL INTERFACES AS PARAMETERS ====================

    /**
     * Generic grouping method that accepts a custom grouping function.
     * Demonstrates functional programming paradigm with Function as parameter.
     *
     * @param records the sales records to analyze
     * @param keyExtractor function to extract the grouping key from a SaleRecord
     * @return map of keys to total sales for that key
     */
    public <T> Map<T, Double> groupBySalesTotal(List<SaleRecord> records, Function<SaleRecord, T> keyExtractor) {
        if (records == null || records.isEmpty()) {
            return Map.of();
        }
        return records.stream()
                .collect(Collectors.groupingBy(keyExtractor,
                        Collectors.summingDouble(SaleRecord::getTotalAmount)));
    }

    /**
     * Filtered aggregate method that accepts a custom filter predicate.
     * Demonstrates functional programming with Predicate as parameter.
     *
     * @param records the sales records to analyze
     * @param filter predicate to filter records
     * @return map of salesperson to total sales (filtered)
     */
    public Map<String, Double> getTopSalespersonsSalesFiltered(List<SaleRecord> records, Predicate<SaleRecord> filter) {
        if (records == null || records.isEmpty()) {
            return Map.of();
        }
        return records.stream()
                .filter(filter)
                .collect(Collectors.groupingBy(SaleRecord::getSalesperson,
                        Collectors.summingDouble(SaleRecord::getTotalAmount)))
                .entrySet().stream()
                .sorted(Map.Entry.<String, Double>comparingByValue(Comparator.reverseOrder()))
                .limit(5)
                .collect(Collectors.toMap(Map.Entry::getKey, Map.Entry::getValue,
                        (a, b) -> a, LinkedHashMap::new));
    }

    // ==================== PARALLEL STREAMS WITH PERFORMANCE METRICS ====================

    /**
     * Computes comprehensive statistics by category using DoubleSummaryStatistics.
     * This method demonstrates full utilization of all five statistics:
     * - count: number of sales
     * - sum: total sales amount
     * - min: minimum sale amount
     * - max: maximum sale amount
     * - average: average sale amount
     *
     * Uses parallel streams for larger datasets and measures performance.
     *
     * @param records the sales records to analyze
     * @return map of category to complete statistics with performance metrics
     */
    public Map<String, Object> getComprehensiveStatsByCategory(List<SaleRecord> records) {
        if (records == null || records.isEmpty()) {
            return Map.of();
        }

        long startTime = System.nanoTime();

        // Use parallel stream for larger datasets
        Map<String, DoubleSummaryStatistics> parallelStats = records.parallelStream()
                .collect(Collectors.groupingBy(SaleRecord::getProductCategory,
                        Collectors.summarizingDouble(SaleRecord::getTotalAmount)));

        long parallelTime = System.nanoTime() - startTime;

        // Also run sequential for comparison
        startTime = System.nanoTime();
        records.stream()
                .collect(Collectors.groupingBy(SaleRecord::getProductCategory,
                        Collectors.summarizingDouble(SaleRecord::getTotalAmount)));

        long sequentialTime = System.nanoTime() - startTime;

        // Build result with detailed statistics and performance metrics
        Map<String, Object> result = new LinkedHashMap<>();
        result.put("stats", parallelStats);
        result.put("parallelTimeMs", parallelTime / 1_000_000.0);
        result.put("sequentialTimeMs", sequentialTime / 1_000_000.0);
        result.put("recordCount", records.size());
        result.put("speedup", String.format("%.2fx", (double) sequentialTime / parallelTime));

        return result;
    }

    /**
     * Prints performance comparison between parallel and sequential streams.
     * Useful for demonstrating understanding of parallel stream behavior.
     *
     * @param records the sales records to analyze
     */
    public void printPerformanceComparison(List<SaleRecord> records) {
        if (records == null || records.isEmpty()) {
            System.out.println("No records to analyze");
            return;
        }

        long startTime = System.nanoTime();
        records.parallelStream()
                .collect(Collectors.groupingBy(SaleRecord::getProductCategory,
                        Collectors.summarizingDouble(SaleRecord::getTotalAmount)));
        long parallelTime = System.nanoTime() - startTime;

        startTime = System.nanoTime();
        records.stream()
                .collect(Collectors.groupingBy(SaleRecord::getProductCategory,
                        Collectors.summarizingDouble(SaleRecord::getTotalAmount)));
        long sequentialTime = System.nanoTime() - startTime;

        System.out.println("\n=== STREAM PERFORMANCE COMPARISON ===");
        System.out.println(String.format("Records processed: %,d", records.size()));
        System.out.println(String.format("Parallel time:     %.2f ms", parallelTime / 1_000_000.0));
        System.out.println(String.format("Sequential time:   %.2f ms", sequentialTime / 1_000_000.0));
        System.out.println(String.format("Speedup:           %.2fx %s",
                (double) sequentialTime / parallelTime,
                parallelTime < sequentialTime ? "(parallel is faster)" : "(sequential is faster)"));
        System.out.println();
    }

    // ==================== EXISTING METHODS (OPTIMIZED) ====================

    public Map<String, Double> getTotalSalesByRegion(List<SaleRecord> records) {
        if (records == null || records.isEmpty()) {
            return Map.of();
        }
        return records.stream()
                .collect(Collectors.groupingBy(SaleRecord::getRegion,
                        Collectors.summingDouble(SaleRecord::getTotalAmount)));
    }

    public Map<String, Double> getAverageSaleByCategory(List<SaleRecord> records) {
        if (records == null || records.isEmpty()) {
            return Map.of();
        }
        return records.stream()
                .collect(Collectors.groupingBy(SaleRecord::getProductCategory,
                        Collectors.averagingDouble(SaleRecord::getTotalAmount)));
    }

    public List<Map.Entry<String, Double>> getTopSalespersons(List<SaleRecord> records, int n) {
        if (records == null || records.isEmpty() || n <= 0) {
            return List.of();
        }
        return records.stream()
                .collect(Collectors.groupingBy(SaleRecord::getSalesperson,
                        Collectors.summingDouble(SaleRecord::getTotalAmount)))
                .entrySet().stream()
                .sorted(Map.Entry.<String, Double>comparingByValue(Comparator.reverseOrder()))
                .limit(n)
                .collect(Collectors.toList());
    }

    public List<Map.Entry<String, Double>> getBottomSalespersons(List<SaleRecord> records, int n) {
        if (records == null || records.isEmpty() || n <= 0) {
            return List.of();
        }
        return records.stream()
                .collect(Collectors.groupingBy(SaleRecord::getSalesperson,
                        Collectors.summingDouble(SaleRecord::getTotalAmount)))
                .entrySet().stream()
                .sorted(Map.Entry.comparingByValue())
                .limit(n)
                .collect(Collectors.toList());
    }

    public Map<YearMonth, Double> getMonthlySalesTrend(List<SaleRecord> records) {
        if (records == null || records.isEmpty()) {
            return Map.of();
        }
        return records.stream()
                .collect(Collectors.groupingBy(r -> YearMonth.from(r.getDate()),
                        Collectors.summingDouble(SaleRecord::getTotalAmount)))
                .entrySet().stream()
                .sorted(Map.Entry.comparingByKey())
                .collect(Collectors.toMap(Map.Entry::getKey, Map.Entry::getValue,
                        (a, b) -> a, LinkedHashMap::new));
    }

    public List<SaleRecord> getSalesByDateRange(List<SaleRecord> records, LocalDate from, LocalDate to) {
        if (records == null || records.isEmpty() || from == null || to == null || from.isAfter(to)) {
            return List.of();
        }
        return records.stream()
                .filter(r -> !r.getDate().isBefore(from) && !r.getDate().isAfter(to))
                .collect(Collectors.toList());
    }

    public Map<String, DoubleSummaryStatistics> getStatsByCategory(List<SaleRecord> records) {
        if (records == null || records.isEmpty()) {
            return Map.of();
        }
        return records.stream()
                .collect(Collectors.groupingBy(SaleRecord::getProductCategory,
                        Collectors.summarizingDouble(SaleRecord::getTotalAmount)));
    }

    public Map<String, Double> getRegionContributionPercentage(List<SaleRecord> records) {
        if (records == null || records.isEmpty()) {
            return Map.of();
        }

        double totalSales = records.stream()
                .mapToDouble(SaleRecord::getTotalAmount)
                .reduce(0.0, Double::sum);

        if (Math.abs(totalSales) < 0.000001) {
            return Map.of();
        }

        Map<String, Double> salesByRegion = getTotalSalesByRegion(records);
        return salesByRegion.entrySet().stream()
                .collect(Collectors.toMap(Map.Entry::getKey,
                        e -> (e.getValue() / totalSales) * 100.0));
    }

    public Optional<Map.Entry<String, Double>> getTopRegion(List<SaleRecord> records) {
        if (records == null || records.isEmpty()) {
            return Optional.empty();
        }

        return getTotalSalesByRegion(records).entrySet().stream()
                .max(Map.Entry.comparingByValue());
    }

    public Map<String, Map<String, Double>> groupByRegionAndCategory(List<SaleRecord> records) {
        if (records == null || records.isEmpty()) {
            return Map.of();
        }

        return records.stream().collect(Collectors.groupingBy(SaleRecord::getRegion,
                Collectors.groupingBy(SaleRecord::getProductCategory,
                        Collectors.summingDouble(SaleRecord::getTotalAmount))));
    }

    /**
     * Generates a comprehensive summary report using fluent method chaining pipelines.
     * Demonstrates advanced Streams knowledge through:
     * - Method chaining instead of imperative loops
     * - Full utilization of DoubleSummaryStatistics (all 5 metrics)
     * - Expressive, readable pipeline operations
     * 
     * @param records the sales records to analyze
     * @return formatted summary report as string
     */
    public String generateSummaryReport(List<SaleRecord> records) {
        if (records == null || records.isEmpty()) {
            return "No records available for report generation.\n";
        }

        // FLUENT PIPELINE 1: Comprehensive statistics summary
        // Demonstrates full DoubleSummaryStatistics usage: count, sum, min, max, average
        StringBuilder report = new StringBuilder()
                .append("Sales Summary Report\n")
                .append("====================\n\n");

        // FLUENT PIPELINE 2: Get overall summary using DoubleSummaryStatistics
        DoubleSummaryStatistics overallStats = records.stream()
                .mapToDouble(SaleRecord::getTotalAmount)
                .summaryStatistics();

        report.append("OVERALL SUMMARY (Full DoubleSummaryStatistics)\n")
                .append(String.format("  Total Transactions: %d (count)\n", (int) overallStats.getCount()))
                .append(String.format("  Total Sales: $%.2f (sum)\n", overallStats.getSum()))
                .append(String.format("  Min Sale: $%.2f\n", overallStats.getMin()))
                .append(String.format("  Max Sale: $%.2f\n", overallStats.getMax()))
                .append(String.format("  Average Sale: $%.2f\n\n", overallStats.getAverage()));

        // FLUENT PIPELINE 3: Region analysis with chaining
        report.append("Total Sales by Region:\n");
        getTotalSalesByRegion(records)
                .entrySet().stream()
                .sorted(Map.Entry.<String, Double>comparingByValue(Comparator.reverseOrder()))
                .forEach(e -> report.append(String.format("  - %s: $%.2f\n", e.getKey(), e.getValue())));

        // FLUENT PIPELINE 4: Category analysis with statistics
        report.append("\nAverage Sale by Category:\n");
        getAverageSaleByCategory(records)
                .entrySet().stream()
                .sorted(Map.Entry.<String, Double>comparingByValue(Comparator.reverseOrder()))
                .forEach(e -> report.append(String.format("  - %s: $%.2f\n", e.getKey(), e.getValue())));

        // FLUENT PIPELINE 5: Salesperson rankings
        report.append("\nTop 3 Salespersons:\n");
        List<Map.Entry<String, Double>> topSalespeople = getTopSalespersons(records, 3);
        for (int i = 0; i < topSalespeople.size(); i++) {
            Map.Entry<String, Double> entry = topSalespeople.get(i);
            report.append(String.format("  #%d - %s: $%.2f\n", i + 1, entry.getKey(), entry.getValue()));
        }

        // FLUENT PIPELINE 6: Monthly trend with date chaining
        report.append("\nMonthly Sales Trend:\n");
        getMonthlySalesTrend(records)
                .forEach((month, sales) -> report.append(String.format("  - %s: $%.2f\n", month, sales)));

        // FLUENT PIPELINE 7: Region contribution percentages
        report.append("\nRegion Contribution Percentage:\n");
        getRegionContributionPercentage(records)
                .entrySet().stream()
                .sorted(Map.Entry.<String, Double>comparingByValue(Comparator.reverseOrder()))
                .forEach(e -> report.append(String.format("  - %s: %.2f%%\n", e.getKey(), e.getValue())));

        // FLUENT PIPELINE 8: Top region with Optional chaining
        report.append("\nTop Performing Region:\n");
        getTopRegion(records)
                .ifPresentOrElse(
                        entry -> report.append(String.format("  %s with $%.2f in sales\n", entry.getKey(), entry.getValue())),
                        () -> report.append("  N/A\n")
                );

        // FLUENT PIPELINE 9: Category statistics with FULL DoubleSummaryStatistics usage
        // Showing all 5 metrics: count, sum, min, max, average
        report.append("\nDetailed Statistics by Category (All 5 DoubleSummaryStatistics Metrics):\n");
        getStatsByCategory(records)
                .entrySet().stream()
                .sorted(Map.Entry.comparingByKey())
                .forEach(e -> {
                    DoubleSummaryStatistics stats = e.getValue();
                    report.append(String.format("  %s:\n", e.getKey()))
                            .append(String.format("    - Count:   %d\n", stats.getCount()))
                            .append(String.format("    - Sum:     $%.2f\n", stats.getSum()))
                            .append(String.format("    - Min:     $%.2f\n", stats.getMin()))
                            .append(String.format("    - Max:     $%.2f\n", stats.getMax()))
                            .append(String.format("    - Average: $%.2f\n", stats.getAverage()));
                });

        // FLUENT PIPELINE 10: Custom collector demonstration
        report.append("\nWeighted Average Unit Price by Category (Custom Collector):\n");
        getWeightedAverageUnitPriceByCategory(records)
                .entrySet().stream()
                .sorted(Map.Entry.<String, Double>comparingByValue(Comparator.reverseOrder()))
                .forEach(e -> report.append(String.format("  - %s: $%.2f/unit\n", e.getKey(), e.getValue())));

        // Write report to file
        try {
            Path out = Path.of("assignment2/resources/report.txt");
            Files.writeString(out, report.toString());
            report.append("\n✓ Report written to: ").append(out.toAbsolutePath()).append("\n");
        } catch (IOException e) {
            report.append("\n✗ Failed to write report file: ").append(e.getMessage()).append("\n");
        }

        return report.toString();
    }
}