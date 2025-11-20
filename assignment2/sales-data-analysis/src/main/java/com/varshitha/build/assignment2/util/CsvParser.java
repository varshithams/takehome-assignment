package com.varshitha.build.assignment2.util;

import com.varshitha.build.assignment2.model.SalesRecord;

import java.time.LocalDate;

/**
 * Utility class responsible for converting raw CSV lines
 * into strongly-typed SalesRecord instances.
 *
 * Keeping parsing logic here keeps the CsvReaderService simple and
 * allows us to test parsing logic in isolation if needed.
 */
public final class CsvParser {

    private CsvParser() { }

    /**
     * Parses a CSV line (excluding header) into a SalesRecord.
     *
     * Expected format:
     * date,region,category,product,quantity,unit_price,salesperson
     *
     * @param line single CSV line (without header)
     * @return parsed {@link com.varshitha.build.assignment2.model.SalesRecord}
     */
    public static SalesRecord parseLine(String line) {
        String[] tokens = line.split(",", -1); // keep empty columns
        if (tokens.length != 7) {
            throw new IllegalArgumentException("Invalid CSV line (expected 7 columns): " + line);
        }

        LocalDate date = LocalDate.parse(tokens[0].trim()); // parse date
        String region = tokens[1].trim(); // region
        String category = tokens[2].trim(); // category
        String product = tokens[3].trim(); // product
        int quantity = Integer.parseInt(tokens[4].trim()); // quantity
        double unitPrice = Double.parseDouble(tokens[5].trim()); // unit price
        String salesperson = tokens[6].trim(); // salesperson

        return new SalesRecord(date, region, category, product, quantity, unitPrice, salesperson);
    }
}
