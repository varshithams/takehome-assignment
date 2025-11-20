package com.varshitha.build.assignment2;

import com.varshitha.build.assignment2.model.SalesRecord;
import com.varshitha.build.assignment2.service.CsvReaderService;
import com.varshitha.build.assignment2.service.SalesAnalysisService;

import java.io.IOException;
import java.nio.file.Path;
import java.util.List;
import java.util.Map;

/**
 * Application entry point for Assignment 2.
 *
 * This class is intentionally small; it wires together the IO layer (CsvReaderService)
 * and the pure analysis layer (SalesAnalysisService), then prints the results.
 */
public class App {

    /**
     * Main application that reads the CSV dataset and prints a few analysis
     * summaries to stdout. This method is intentionally simple – the heavy
     * lifting is delegated to {@link CsvReaderService} and {@link SalesAnalysisService}.
     *
     * @param args command-line arguments (ignored)
     * @throws IOException if reading the CSV file fails
     */
    public static void main(String[] args) throws IOException {
        Path csvPath = Path.of("data", "sales.csv"); // expected dataset location

        CsvReaderService readerService = new CsvReaderService(); // IO + parsing
        SalesAnalysisService analysisService = new SalesAnalysisService(); // pure analysis

        List<SalesRecord> records = readerService.loadFromFile(csvPath); // read dataset

        System.out.println("Loaded " + records.size() + " sales records.");
        System.out.println("--------------------------------------------------");

        double totalRevenue = analysisService.computeTotalRevenue(records); // total revenue
        System.out.printf("Total revenue: %.2f%n", totalRevenue);

        System.out.println("\nRevenue by region:");
        Map<String, Double> revenueByRegion = analysisService.revenueByRegion(records); // group by region
        revenueByRegion.forEach((region, revenue) ->
                System.out.printf("  %-6s : %.2f%n", region, revenue));

        System.out.println("\nQuantity sold by product:");
        analysisService.quantityByProduct(records).forEach((product, qty) ->
                System.out.printf("  %-10s : %d%n", product, qty));

        System.out.println("\nDaily revenue (first 10 days shown):");
        analysisService.dailyRevenue(records).entrySet().stream()
                .sorted(Map.Entry.comparingByKey()) // sort by date
                .limit(10) // show only first 10 days
                .forEach(entry ->
                        System.out.printf("  %s : %.2f%n", entry.getKey(), entry.getValue()));

        System.out.println("\nAverage unit price per product:");
        analysisService.averagePricePerProduct(records).forEach((product, avgPrice) ->
                System.out.printf("  %-10s : %.2f%n", product, avgPrice));

        System.out.println("\nHighest revenue single sale:");
        analysisService.highestRevenueSale(records)
                .ifPresentOrElse(
                        record -> System.out.println("  " + record),
                        () -> System.out.println("  No records found.")
                );
    }
}
