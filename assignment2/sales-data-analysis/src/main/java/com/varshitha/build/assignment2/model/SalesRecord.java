package com.varshitha.build.assignment2.model;

import java.time.LocalDate;
import java.util.Objects;

/**
 * Immutable domain model representing a single sales transaction.
 *
 * Each record is one row from sales.csv and can be processed using Java Streams.
 * Keeping this model small and immutable makes it easy to test and reason about.
 */
public final class SalesRecord {

    private final LocalDate date;
    private final String region;
    private final String category;
    private final String product;
    private final int quantity;
    private final double unitPrice;
    private final String salesperson;

    /**
     * Construct a SalesRecord.
     *
     * @param date the date of the sale
     * @param region geographic region of the sale
     * @param category product category
     * @param product product name
     * @param quantity number of units sold
     * @param unitPrice price per unit
     * @param salesperson name of the salesperson
     */
    public SalesRecord(LocalDate date,
                       String region,
                       String category,
                       String product,
                       int quantity,
                       double unitPrice,
                       String salesperson) {
        this.date = Objects.requireNonNull(date); // sale date
        this.region = Objects.requireNonNull(region); // region
        this.category = Objects.requireNonNull(category); // product category
        this.product = Objects.requireNonNull(product); // product name
        this.quantity = quantity; // units sold
        this.unitPrice = unitPrice; // price per unit
        this.salesperson = Objects.requireNonNull(salesperson); // seller
    }

    public LocalDate getDate() {
        return date;
    }

    /** @return the sale region */
    public String getRegion() {
        return region;
    }

    /** @return the product category */
    public String getCategory() {
        return category;
    }

    /** @return the product name */
    public String getProduct() {
        return product;
    }

    /** @return the quantity sold */
    public int getQuantity() {
        return quantity;
    }

    /** @return the unit price */
    public double getUnitPrice() {
        return unitPrice;
    }

    /** @return the salesperson's name */
    public String getSalesperson() {
        return salesperson;
    }

    /**
     * Convenience method often used in analyses to compute revenue for this sale.
     *
     * @return the computed revenue (quantity * unitPrice)
     */
    public double getRevenue() {
        return quantity * unitPrice;
    }

    @Override
    public String toString() {
        return "SalesRecord{" +
               "date=" + date +
               ", region='" + region + '\'' +
               ", category='" + category + '\'' +
               ", product='" + product + '\'' +
               ", quantity=" + quantity +
               ", unitPrice=" + unitPrice +
               ", salesperson='" + salesperson + '\'' +
               '}';
    }
}
