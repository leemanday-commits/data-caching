package com.ancestry.search.services.datacaching.service;

import com.ancestry.search.services.datacaching.contract.DataEntryRecord;
import com.ancestry.search.services.datacaching.contract.DataEntryResponse;
import com.ancestry.search.services.datacaching.exception.ResourceNotFoundException;
import com.ancestry.search.services.datacaching.provider.DataCache;
import java.time.LocalDateTime;
import java.util.Optional;
import org.mockito.Mock;
import org.mockito.Mockito;
import org.mockito.MockitoAnnotations;
import org.testng.Assert;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

public class DataServiceImplTest {

    @Mock
    private DataCache dataCache;

    private DataServiceImpl dataService;

    @BeforeMethod
    public void setUp() {
        MockitoAnnotations.openMocks(this);
        dataService = new DataServiceImpl(dataCache);
    }

    @Test
    public void testGetEntryByNumericId() {
        LocalDateTime creation = LocalDateTime.of(2024, 1, 15, 10, 0);
        LocalDateTime updated = LocalDateTime.of(2024, 6, 20, 12, 0);
        DataEntryRecord record = new DataEntryRecord(1000, "name3E8", "live", creation, updated,
                "Description for name3E8");

        Mockito.when(dataCache.findByIdentifier("live", "1000")).thenReturn(Optional.of(record));

        DataEntryResponse response = dataService.getEntry("live", "1000");

        Assert.assertNotNull(response);
        Assert.assertEquals(response.getState(), "live");
        Assert.assertEquals(response.getCreationDate(), creation);
        Assert.assertEquals(response.getLastUpdated(), updated);
        Assert.assertEquals(response.getDescription(), "Description for name3E8");
    }

    @Test
    public void testGetEntryByName() {
        LocalDateTime creation = LocalDateTime.of(2024, 1, 15, 10, 0);
        LocalDateTime updated = LocalDateTime.of(2024, 6, 20, 12, 0);
        DataEntryRecord record = new DataEntryRecord(1000, "name3E8", "live", creation, updated,
                "Description for name3E8");

        Mockito.when(dataCache.findByIdentifier("live", "name3E8")).thenReturn(Optional.of(record));

        DataEntryResponse response = dataService.getEntry("live", "name3E8");

        Assert.assertNotNull(response);
        Assert.assertEquals(response.getState(), "live");
    }

    @Test(expectedExceptions = ResourceNotFoundException.class)
    public void testGetEntryNotFoundThrows() {
        Mockito.when(dataCache.findByIdentifier("live", "9999")).thenReturn(Optional.empty());
        dataService.getEntry("live", "9999");
    }

    @Test(expectedExceptions = ResourceNotFoundException.class)
    public void testGetEntryUnknownEnvironmentThrows() {
        Mockito.when(dataCache.findByIdentifier("unknown", "1000")).thenReturn(Optional.empty());
        dataService.getEntry("unknown", "1000");
    }
}
