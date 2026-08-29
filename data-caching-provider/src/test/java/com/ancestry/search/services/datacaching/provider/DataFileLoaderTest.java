package com.ancestry.search.services.datacaching.provider;

import com.ancestry.search.services.datacaching.contract.DataEntryRecord;
import java.util.List;
import org.testng.Assert;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

public class DataFileLoaderTest {

    private DataFileLoader dataFileLoader;

    @BeforeClass
    public void setUp() {
        dataFileLoader = new DataFileLoader();
    }

    @Test
    public void testLoadDevEnvironment() {
        List<DataEntryRecord> records = dataFileLoader.loadForEnvironment("dev");
        Assert.assertNotNull(records);
        Assert.assertEquals(records.size(), 1000);
    }

    @Test
    public void testLoadStageEnvironment() {
        List<DataEntryRecord> records = dataFileLoader.loadForEnvironment("stage");
        Assert.assertNotNull(records);
        Assert.assertEquals(records.size(), 1000);
    }

    @Test
    public void testLoadLiveEnvironment() {
        List<DataEntryRecord> records = dataFileLoader.loadForEnvironment("live");
        Assert.assertNotNull(records);
        Assert.assertEquals(records.size(), 1000);
    }

    @Test
    public void testLoadCaseInsensitive() {
        List<DataEntryRecord> records = dataFileLoader.loadForEnvironment("LIVE");
        Assert.assertNotNull(records);
        Assert.assertEquals(records.size(), 1000);
    }

    @Test
    public void testLoadUnknownEnvironmentReturnsEmpty() {
        List<DataEntryRecord> records = dataFileLoader.loadForEnvironment("unknown");
        Assert.assertNotNull(records);
        Assert.assertTrue(records.isEmpty());
    }

    @Test
    public void testFirstRecordHasCorrectIdAndName() {
        List<DataEntryRecord> records = dataFileLoader.loadForEnvironment("live");
        DataEntryRecord first = records.get(0);
        Assert.assertEquals(first.getId(), 1000);
        Assert.assertEquals(first.getName(), "name3E8");
        Assert.assertEquals(first.getDescription(), "Description for name3E8");
    }

    @Test
    public void testRecordStateIsValid() {
        List<DataEntryRecord> records = dataFileLoader.loadForEnvironment("live");
        for (DataEntryRecord record : records) {
            Assert.assertTrue(
                    record.getState().equals("dev") ||
                    record.getState().equals("stage") ||
                    record.getState().equals("live"),
                    "Invalid state: " + record.getState());
        }
    }

    @Test
    public void testLastUpdatedNotBeforeCreationDate() {
        List<DataEntryRecord> records = dataFileLoader.loadForEnvironment("live");
        for (DataEntryRecord record : records) {
            Assert.assertFalse(
                    record.getLastUpdated().isBefore(record.getCreationDate()),
                    "lastUpdated is before creationDate for record id=" + record.getId());
        }
    }
}
