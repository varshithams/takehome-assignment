package com.varshitha.build.assignment2;

import java.io.IOException;
import java.io.PrintWriter;
import java.nio.file.Files;
import java.nio.file.Path;
import java.time.LocalDate;
import java.util.List;
import java.util.Random;

/**
 * One-time utility used to generate a synthetic sales.csv dataset
 * with ~200 rows. This is NOT part of the core solution logic.
 *
 * You can run this once, commit the generated data/sales.csv file,
 * and then ignore this class afterwards.
 */
public final class DataGenerator {

    private static final List<String> REGIONS = List.of("North", "South", "East", "West");
    private static final List<String> PRODUCTS = List.of("Keyboard", "Mouse", "Laptop",
            "Monitor", "Headphones", "Webcam", "Chair", "Desk");
    private static final List<String> CATEGORIES = List.of("Accessories", "Computer",
            "Furniture", "Peripherals");
    private static final List<String> SALESPERSONS = List.of("Alice", "Bob", "Charlie",
            "Dana", "Eve", "Frank");

    private static final int ROW_COUNT = 200;

    private DataGenerator() { }
    /**
     * One-off CLI entry point to generate a deterministic synthetic CSV dataset
     * placed in the {@code data/} directory as {@code sales.csv}.
     *
     * @param args command-line arguments (ignored)
     * @throws IOException if writing the output file fails
     */
    public static void main(String[] args) throws IOException {
        Path dataDir = Path.of("data");
        if (!Files.exists(dataDir)) {
            Files.createDirectories(dataDir);
        }

        Path file = dataDir.resolve("sales.csv");

        try (PrintWriter writer = new PrintWriter(Files.newBufferedWriter(file))) {
            writer.println("date,region,category,product,quantity,unit_price,salesperson");

            Random random = new Random(42); // fixed seed → deterministic data

            LocalDate startDate = LocalDate.of(2024, 1, 1);

            for (int i = 0; i < ROW_COUNT; i++) {
                LocalDate date = startDate.plusDays(random.nextInt(60));
                String region = pickRandom(REGIONS, random);
                String product = pickRandom(PRODUCTS, random);
                String category = pickRandom(CATEGORIES, random);
                String salesperson = pickRandom(SALESPERSONS, random);

                int quantity = 1 + random.nextInt(10); // 1..10
                double basePrice = switch (product) {
                    case "Laptop" -> 1200.0;
                    case "Monitor" -> 250.0;
                    case "Chair" -> 150.0;
                    case "Desk" -> 300.0;
                    default -> 40.0;
                };
                // Add a bit of noise to price
                double unitPrice = basePrice + random.nextDouble() * 50.0;

                writer.printf("%s,%s,%s,%s,%d,%.2f,%s%n",
                        date, region, category, product, quantity, unitPrice, salesperson);
            }
        }

        System.out.println("Generated dataset at: " + file.toAbsolutePath());
    }

    /**
     * Pick a random element from the provided list using the supplied Random
     * instance so callers can control determinism via seed.
     *
     * @param values the list of candidate strings (must be non-empty)
     * @param random the Random instance to use for selection
     * @return a randomly chosen element from {@code values}
     */
    private static String pickRandom(List<String> values, Random random) {
        return values.get(random.nextInt(values.size()));
    }
}
