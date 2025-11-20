package com.varshitha.build.assignment2.service;

import com.varshitha.build.assignment2.model.SalesRecord;
import com.varshitha.build.assignment2.util.CsvParser;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.List;
import java.util.stream.Collectors;
import java.util.stream.Stream;

/**
 * Service responsible for reading the CSV file from disk and turning it
 * into a List<SalesRecord> using the Streams API.
 *
 * DESIGN NOTE:
 *  - This class deals only with IO + parsing.
 *  - It deliberately returns a List so that computational analysis can be
 *    pure and side-effect-free in SalesAnalysisService.
 */
public class CsvReaderService {

    /**
     * Reads all non-header lines from the CSV at the given path and converts
     * them into SalesRecord objects.
     *
     * @param csvPath path to the CSV file
     * @return list of parsed {@link SalesRecord} instances
     * @throws IOException if an IO error occurs while reading the file
     */
    public List<SalesRecord> loadFromFile(Path csvPath) throws IOException {
        // try-with-resources ensures the file handle is closed
        try (Stream<String> lines = Files.lines(csvPath)) {
            return lines
                    .skip(1)                     // skip header row
                    .filter(line -> !line.isBlank())
                    .map(CsvParser::parseLine)   // parse CSV line into SalesRecord
                    .collect(Collectors.toList()); // create a List from the stream
        }
    }
}
