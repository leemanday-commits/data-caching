package com.ancestry.search.services.datacaching.provider;

import com.ancestry.search.services.datacaching.contract.DataEntryRecord;
import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;
import org.testng.Assert;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

public class DataCacheTest {

    private DataCache dataCache;

    @BeforeClass
    public void setUp() {
        dataCache = new DataCache(new DataFileLoader());
        dataCache.loadEnvironment("live");
    }

    @Test
    public void testIsEnvironmentLoaded() {
        Assert.assertTrue(dataCache.isEnvironmentLoaded("live"));
        Assert.assertFalse(dataCache.isEnvironmentLoaded("unknown"));
    }

    @Test
    public void testIsEnvironmentLoadedCaseInsensitive() {
        Assert.assertTrue(dataCache.isEnvironmentLoaded("LIVE"));
        Assert.assertTrue(dataCache.isEnvironmentLoaded("Live"));
    }

    @Test
    public void testFindByNumericId() {
        Optional<DataEntryRecord> result = dataCache.findByIdentifier("live", "1000");
        Assert.assertTrue(result.isPresent());
        Assert.assertEquals(result.get().getId(), 1000);
        Assert.assertEquals(result.get().getName(), "name3E8");
    }

    @Test
    public void testFindByName() {
        Optional<DataEntryRecord> result = dataCache.findByIdentifier("live", "name3E8");
        Assert.assertTrue(result.isPresent());
        Assert.assertEquals(result.get().getId(), 1000);
    }

    @Test
    public void testFindByIdAndNameReturnSameRecord() {
        Optional<DataEntryRecord> byId = dataCache.findByIdentifier("live", "1000");
        Optional<DataEntryRecord> byName = dataCache.findByIdentifier("live", "name3E8");
        Assert.assertTrue(byId.isPresent());
        Assert.assertTrue(byName.isPresent());
        Assert.assertEquals(byId.get(), byName.get());
    }

    @Test
    public void testFindByIdentifierNotFound() {
        Optional<DataEntryRecord> result = dataCache.findByIdentifier("live", "nonexistent");
        Assert.assertFalse(result.isPresent());
    }

    @Test
    public void testFindByIdentifierUnknownEnvironment() {
        Optional<DataEntryRecord> result = dataCache.findByIdentifier("unknown", "1000");
        Assert.assertFalse(result.isPresent());
    }

    @Test
    public void testLoadMultipleEnvironments() {
        dataCache.loadEnvironment("dev");
        dataCache.loadEnvironment("stage");
        Assert.assertTrue(dataCache.isEnvironmentLoaded("dev"));
        Assert.assertTrue(dataCache.isEnvironmentLoaded("stage"));
        Assert.assertTrue(dataCache.isEnvironmentLoaded("live"));
    }

    @Test
    public void testLastEntryAccessibleByNumericId() {
        Optional<DataEntryRecord> result = dataCache.findByIdentifier("live", "1999");
        Assert.assertTrue(result.isPresent());
        Assert.assertEquals(result.get().getId(), 1999);
        Assert.assertEquals(result.get().getName(), "name7CF");
    }

    @Test
    public void testDescriptionFormat() {
        Optional<DataEntryRecord> result = dataCache.findByIdentifier("live", "1000");
        Assert.assertTrue(result.isPresent());
        Assert.assertEquals(result.get().getDescription(), "Description for name3E8");
    }
}
