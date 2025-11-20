package com.varshitha.build.assignment2;

import com.varshitha.build.assignment2.model.SalesRecord;
import com.varshitha.build.assignment2.service.CsvReaderService;
import org.junit.jupiter.api.Test;

import java.io.IOException;
import java.nio.file.Path;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Lightweight integration test ensuring that CsvReaderService can read
 * the generated sales.csv and parse at least one record.
 *
 * We don't assert exact aggregate values here – those are covered by
 * SalesAnalysisServiceTest – but we validate that IO + parsing works.
 */
class CsvReaderServiceTest {

    @Test
    void loadFromFileShouldReturnNonEmptyList() throws IOException {
        CsvReaderService reader = new CsvReaderService();
        Path csvPath = Path.of("data", "sales.csv");

        List<SalesRecord> records = reader.loadFromFile(csvPath);
        assertFalse(records.isEmpty(), "Expected some records to be loaded");
    }
}
