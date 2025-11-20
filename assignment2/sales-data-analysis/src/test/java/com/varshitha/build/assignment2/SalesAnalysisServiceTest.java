package com.varshitha.build.assignment2;

import com.varshitha.build.assignment2.model.SalesRecord;
import com.varshitha.build.assignment2.service.SalesAnalysisService;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.time.LocalDate;
import java.util.List;
import java.util.Map;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for SalesAnalysisService.
 *
 * These tests operate on a small set of synthetic records with hand-calculated
 * expected values so that we can verify our stream pipelines are correct.
 */
class SalesAnalysisServiceTest {

    private SalesAnalysisService service;
    private List<SalesRecord> sampleRecords;

    @BeforeEach
    void setUp() {
        service = new SalesAnalysisService();

        sampleRecords = List.of(
                new SalesRecord(LocalDate.of(2024, 1, 1), "North", "Accessories",
                        "Keyboard", 2, 50.0, "Alice"),        // revenue = 100
                new SalesRecord(LocalDate.of(2024, 1, 1), "North", "Accessories",
                        "Mouse", 3, 20.0, "Bob"),             // revenue = 60
                new SalesRecord(LocalDate.of(2024, 1, 2), "South", "Computer",
                        "Laptop", 1, 1000.0, "Charlie"),      // revenue = 1000
                new SalesRecord(LocalDate.of(2024, 1, 2), "South", "Peripherals",
                        "Mouse", 1, 25.0, "Dana")             // revenue = 25
        );
    }

    @Test
    void computeTotalRevenueShouldSumAllRecords() {
        double total = service.computeTotalRevenue(sampleRecords);
        // 100 + 60 + 1000 + 25 = 1185
        assertEquals(1185.0, total, 0.0001);
    }

    @Test
    void revenueByRegionShouldGroupCorrectly() {
        Map<String, Double> byRegion = service.revenueByRegion(sampleRecords);
        assertEquals(160.0, byRegion.get("North"), 0.0001);
        assertEquals(1025.0, byRegion.get("South"), 0.0001);
        assertEquals(2, byRegion.size());
    }

    @Test
    void quantityByProductShouldAggregateQuantities() {
        Map<String, Integer> qty = service.quantityByProduct(sampleRecords);
        assertEquals(2, qty.get("Keyboard"));
        assertEquals(4, qty.get("Mouse")); // 3 + 1
        assertEquals(1, qty.get("Laptop"));
    }

    @Test
    void highestRevenueSaleShouldReturnLaptopRecord() {
        var highest = service.highestRevenueSale(sampleRecords);
        assertTrue(highest.isPresent());
        assertEquals("Laptop", highest.get().getProduct());
        assertEquals(1000.0, highest.get().getRevenue(), 0.0001);
    }

    @Test
    void dailyRevenueShouldSumPerDate() {
        Map<LocalDate, Double> daily = service.dailyRevenue(sampleRecords);
        assertEquals(160.0, daily.get(LocalDate.of(2024, 1, 1)), 0.0001);
        assertEquals(1025.0, daily.get(LocalDate.of(2024, 1, 2)), 0.0001);
    }

    @Test
    void averagePricePerProductShouldComputeCorrectAverages() {
        Map<String, Double> avgPrice = service.averagePricePerProduct(sampleRecords);
        assertEquals(50.0, avgPrice.get("Keyboard"), 0.0001);
        // Mouse appears with prices 20 and 25 → average = 22.5
        assertEquals(22.5, avgPrice.get("Mouse"), 0.0001);
    }
}
