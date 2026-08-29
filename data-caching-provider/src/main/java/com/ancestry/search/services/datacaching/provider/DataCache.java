package com.ancestry.search.services.datacaching.provider;

import com.ancestry.search.services.datacaching.contract.DataEntryRecord;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Component;

@Component
public class DataCache {

    private static final Logger LOGGER = LoggerFactory.getLogger(DataCache.class);

    private final DataFileLoader dataFileLoader;
    private final Map<String, Map<String, DataEntryRecord>> cacheByEnvironment;

    public DataCache(DataFileLoader dataFileLoader) {
        this.dataFileLoader = dataFileLoader;
        this.cacheByEnvironment = new HashMap<>();
    }

    public void loadEnvironment(String environment) {
        List<DataEntryRecord> records = dataFileLoader.loadForEnvironment(environment);
        Map<String, DataEntryRecord> envCache = new HashMap<>();
        for (DataEntryRecord record : records) {
            envCache.put(String.valueOf(record.getId()), record);
            envCache.put(record.getName(), record);
        }
        cacheByEnvironment.put(environment.toLowerCase(), Collections.unmodifiableMap(envCache));
        LOGGER.info("Cached {} lookup entries for environment '{}'", envCache.size(), environment);
    }

    public Optional<DataEntryRecord> findByIdentifier(String environment, String identifier) {
        Map<String, DataEntryRecord> envCache = cacheByEnvironment.get(environment.toLowerCase());
        if (envCache == null) {
            LOGGER.warn("No cache loaded for environment '{}'", environment);
            return Optional.empty();
        }
        return Optional.ofNullable(envCache.get(identifier));
    }

    public boolean isEnvironmentLoaded(String environment) {
        return cacheByEnvironment.containsKey(environment.toLowerCase());
    }
}
