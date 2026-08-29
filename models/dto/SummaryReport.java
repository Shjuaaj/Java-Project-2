package assignment2.models.dto;

import java.time.YearMonth;
import java.util.DoubleSummaryStatistics;
import java.util.Map;
import java.util.List;
import java.util.Objects;

/**
 * Data Transfer Object for the complete sales summary report.
 * Contains all aggregated data needed for reporting and analysis.
 */
public class SummaryReport {
    private final int totalTransactions;
    private final double totalSales;
    private final Map<String, Double> totalSalesByRegion;
    private final Map<String, Double> averageSaleByCategory;
    private final List<Map.Entry<String, Double>> topSalespersons;
    private final List<Map.Entry<String, Double>> bottomSalespersons;
    private final Map<YearMonth, Double> monthlySalesTrend;
    private final Map<String, Double> regionContributionPercentage;
    private final String topRegion;
    private final double topRegionSales;
    private final Map<String, DoubleSummaryStatistics> statsByCategory;
    private final Map<String, Map<String, Double>> groupByRegionAndCategory;

    private SummaryReport(Builder builder) {
        this.totalTransactions = builder.totalTransactions;
        this.totalSales = builder.totalSales;
        this.totalSalesByRegion = Objects.requireNonNull(builder.totalSalesByRegion, "totalSalesByRegion is required");
        this.averageSaleByCategory = Objects.requireNonNull(builder.averageSaleByCategory, "averageSaleByCategory is required");
        this.topSalespersons = Objects.requireNonNull(builder.topSalespersons, "topSalespersons is required");
        this.bottomSalespersons = Objects.requireNonNull(builder.bottomSalespersons, "bottomSalespersons is required");
        this.monthlySalesTrend = Objects.requireNonNull(builder.monthlySalesTrend, "monthlySalesTrend is required");
        this.regionContributionPercentage = Objects.requireNonNull(builder.regionContributionPercentage, "regionContributionPercentage is required");
        this.topRegion = builder.topRegion;
        this.topRegionSales = builder.topRegionSales;
        this.statsByCategory = Objects.requireNonNull(builder.statsByCategory, "statsByCategory is required");
        this.groupByRegionAndCategory = Objects.requireNonNull(builder.groupByRegionAndCategory, "groupByRegionAndCategory is required");
    }

    public int getTotalTransactions() {
        return totalTransactions;
    }

    public double getTotalSales() {
        return totalSales;
    }

    public Map<String, Double> getTotalSalesByRegion() {
        return totalSalesByRegion;
    }

    public Map<String, Double> getAverageSaleByCategory() {
        return averageSaleByCategory;
    }

    public List<Map.Entry<String, Double>> getTopSalespersons() {
        return topSalespersons;
    }

    public List<Map.Entry<String, Double>> getBottomSalespersons() {
        return bottomSalespersons;
    }

    public Map<YearMonth, Double> getMonthlySalesTrend() {
        return monthlySalesTrend;
    }

    public Map<String, Double> getRegionContributionPercentage() {
        return regionContributionPercentage;
    }

    public String getTopRegion() {
        return topRegion;
    }

    public double getTopRegionSales() {
        return topRegionSales;
    }

    public Map<String, DoubleSummaryStatistics> getStatsByCategory() {
        return statsByCategory;
    }

    public Map<String, Map<String, Double>> getGroupByRegionAndCategory() {
        return groupByRegionAndCategory;
    }

    /**
     * Builder for constructing SummaryReport instances.
     */
    public static class Builder {
        private int totalTransactions;
        private double totalSales;
        private Map<String, Double> totalSalesByRegion;
        private Map<String, Double> averageSaleByCategory;
        private List<Map.Entry<String, Double>> topSalespersons;
        private List<Map.Entry<String, Double>> bottomSalespersons;
        private Map<YearMonth, Double> monthlySalesTrend;
        private Map<String, Double> regionContributionPercentage;
        private String topRegion;
        private double topRegionSales;
        private Map<String, DoubleSummaryStatistics> statsByCategory;
        private Map<String, Map<String, Double>> groupByRegionAndCategory;

        public Builder totalTransactions(int totalTransactions) {
            this.totalTransactions = totalTransactions;
            return this;
        }

        public Builder totalSales(double totalSales) {
            this.totalSales = totalSales;
            return this;
        }

        public Builder totalSalesByRegion(Map<String, Double> totalSalesByRegion) {
            this.totalSalesByRegion = totalSalesByRegion;
            return this;
        }

        public Builder averageSaleByCategory(Map<String, Double> averageSaleByCategory) {
            this.averageSaleByCategory = averageSaleByCategory;
            return this;
        }

        public Builder topSalespersons(List<Map.Entry<String, Double>> topSalespersons) {
            this.topSalespersons = topSalespersons;
            return this;
        }

        public Builder bottomSalespersons(List<Map.Entry<String, Double>> bottomSalespersons) {
            this.bottomSalespersons = bottomSalespersons;
            return this;
        }

        public Builder monthlySalesTrend(Map<YearMonth, Double> monthlySalesTrend) {
            this.monthlySalesTrend = monthlySalesTrend;
            return this;
        }

        public Builder regionContributionPercentage(Map<String, Double> regionContributionPercentage) {
            this.regionContributionPercentage = regionContributionPercentage;
            return this;
        }

        public Builder topRegion(String topRegion) {
            this.topRegion = topRegion;
            return this;
        }

        public Builder topRegionSales(double topRegionSales) {
            this.topRegionSales = topRegionSales;
            return this;
        }

        public Builder statsByCategory(Map<String, DoubleSummaryStatistics> statsByCategory) {
            this.statsByCategory = statsByCategory;
            return this;
        }

        public Builder groupByRegionAndCategory(Map<String, Map<String, Double>> groupByRegionAndCategory) {
            this.groupByRegionAndCategory = groupByRegionAndCategory;
            return this;
        }

        public SummaryReport build() {
            return new SummaryReport(this);
        }
    }
}