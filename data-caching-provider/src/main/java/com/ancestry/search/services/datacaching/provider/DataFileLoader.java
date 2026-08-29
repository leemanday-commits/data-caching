package com.ancestry.search.services.datacaching.provider;

import com.ancestry.search.services.datacaching.contract.DataEntryRecord;
import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.databind.SerializationFeature;
import com.fasterxml.jackson.datatype.jsr310.JavaTimeModule;
import java.io.IOException;
import java.io.InputStream;
import java.util.Collections;
import java.util.List;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Component;

@Component
public class DataFileLoader {

    private static final Logger LOGGER = LoggerFactory.getLogger(DataFileLoader.class);
    private static final String FILE_PATTERN = "data-%s.json";

    private final ObjectMapper objectMapper;

    public DataFileLoader() {
        this.objectMapper = new ObjectMapper();
        this.objectMapper.registerModule(new JavaTimeModule());
        this.objectMapper.disable(SerializationFeature.WRITE_DATES_AS_TIMESTAMPS);
    }

    public List<DataEntryRecord> loadForEnvironment(String environment) {
        String fileName = String.format(FILE_PATTERN, environment.toLowerCase());
        LOGGER.info("Loading data file: {}", fileName);

        try (InputStream stream = getClass().getClassLoader().getResourceAsStream(fileName)) {
            if (stream == null) {
                LOGGER.error("Data file not found on classpath: {}", fileName);
                return Collections.emptyList();
            }
            List<DataEntryRecord> records = objectMapper.readValue(stream,
                    new TypeReference<List<DataEntryRecord>>() {});
            LOGGER.info("Loaded {} records from {}", records.size(), fileName);
            return records;
        } catch (IOException e) {
            LOGGER.error("Failed to load data file: {}", fileName, e);
            return Collections.emptyList();
        }
    }
}
