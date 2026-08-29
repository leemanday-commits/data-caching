package com.ancestry.search.services.datacaching.config;

import com.ancestry.search.services.datacaching.provider.DataCache;
import java.util.List;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.boot.ApplicationArguments;
import org.springframework.boot.ApplicationRunner;
import org.springframework.stereotype.Component;

@Component
public class CacheInitializer implements ApplicationRunner {

    private static final Logger LOGGER = LoggerFactory.getLogger(CacheInitializer.class);
    private static final List<String> ENVIRONMENTS = List.of("dev", "stage", "live");

    private final DataCache dataCache;

    public CacheInitializer(DataCache dataCache) {
        this.dataCache = dataCache;
    }

    @Override
    public void run(ApplicationArguments args) {
        LOGGER.info("Initializing data cache for all environments...");
        for (String environment : ENVIRONMENTS) {
            dataCache.loadEnvironment(environment);
        }
        LOGGER.info("Data cache initialization complete.");
    }
}
