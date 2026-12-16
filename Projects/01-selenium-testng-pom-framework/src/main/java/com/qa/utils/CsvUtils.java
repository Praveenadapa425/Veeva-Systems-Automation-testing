
package com.qa.utils;

import org.apache.commons.csv.CSVFormat;
import org.apache.commons.csv.CSVParser;
import org.apache.commons.csv.CSVRecord;

import java.io.FileReader;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

public class CsvUtils {

    public static Object[][] readCSVData(String path) {

        List<Object[]> records = new ArrayList<>();

        CSVFormat format = CSVFormat.DEFAULT.builder()
                .setHeader()
                .setSkipHeaderRecord(true)
                .get();

        try (FileReader reader = new FileReader(path);
             CSVParser parser = format.parse(reader)) {

            for (CSVRecord record : parser) {
                records.add(record.toList().toArray());
            }

        } catch (IOException e) {
            System.out.println("Error reading csv: "+e.getMessage());
        }

        return records.toArray(new Object[0][]);
    }
}
