package com.varshitha.build.assignment2.service;

import com.varshitha.build.assignment2.model.SalesRecord;

import java.time.LocalDate;
import java.util.Comparator;
import java.util.List;
import java.util.Map;
import java.util.Optional;

import static java.util.stream.Collectors.*;

/**
 * Core analysis service that exposes high-level methods performing
 * different types of aggregations using Java Streams and lambda expressions.
 *
 * Each method is intentionally pure (no side effects) and takes the
 * List<SalesRecord> as input. This makes it easy to test and reuse.
 */
public class SalesAnalysisService {

    /**
     * Computes total revenue across all sales.
         *
         * @param records list of sales records to analyze
         * @return total revenue across all provided records
     */
    public double computeTotalRevenue(List<SalesRecord> records) {
        return records.stream()
                .mapToDouble(SalesRecord::getRevenue)
                .sum();
    }

    /**
     * Computes total revenue grouped by region.
     *
     * @param records list of sales records to analyze
     * @return map from region to total revenue for that region
     */
    public Map<String, Double> revenueByRegion(List<SalesRecord> records) {
        return records.stream()
                .collect(groupingBy(
                        SalesRecord::getRegion,
                        summingDouble(SalesRecord::getRevenue)
                ));
    }

    /**
     * Computes total quantity sold for each product.
     *
     * @param records list of sales records to analyze
     * @return map from product name to total quantity sold
     */
    public Map<String, Integer> quantityByProduct(List<SalesRecord> records) {
        return records.stream()
                .collect(groupingBy(
                        SalesRecord::getProduct,
                        summingInt(SalesRecord::getQuantity)
                ));
    }

    /**
     * Finds the single sale (row) with the highest revenue.
         *
         * @param records list of sales records to analyze
         * @return an Optional containing the sale with the highest revenue, or empty if none
     */
    public Optional<SalesRecord> highestRevenueSale(List<SalesRecord> records) {
        return records.stream()
                .max(Comparator.comparingDouble(SalesRecord::getRevenue));
    }

    /**
     * Aggregates daily revenue for each date in the dataset.
     *
     * @param records list of sales records to analyze
     * @return map from date to total revenue on that date
     */
    public Map<LocalDate, Double> dailyRevenue(List<SalesRecord> records) {
        return records.stream()
                .collect(groupingBy(
                        SalesRecord::getDate,
                        summingDouble(SalesRecord::getRevenue)
                ));
    }

    /**
     * Computes average unit price per product.
     *
     * Note: This is different from average revenue; we only average the unit_price column.
     *
     * @param records list of sales records to analyze
     * @return map from product to average unit price
     */
    public Map<String, Double> averagePricePerProduct(List<SalesRecord> records) {
        return records.stream()
                .collect(groupingBy(
                        SalesRecord::getProduct,
                        averagingDouble(SalesRecord::getUnitPrice)
                ));
    }
}
