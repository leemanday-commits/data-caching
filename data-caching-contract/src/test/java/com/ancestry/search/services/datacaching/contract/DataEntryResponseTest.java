package com.ancestry.search.services.datacaching.contract;

import java.time.LocalDateTime;
import org.testng.Assert;
import org.testng.annotations.Test;

public class DataEntryResponseTest {

    @Test
    public void testConstructorAndGetters() {
        LocalDateTime creation = LocalDateTime.of(2024, 1, 15, 10, 0);
        LocalDateTime updated = LocalDateTime.of(2024, 6, 20, 12, 0);
        DataEntryResponse response = new DataEntryResponse("live", creation, updated,
                "Description for name3E8");

        Assert.assertEquals(response.getState(), "live");
        Assert.assertEquals(response.getCreationDate(), creation);
        Assert.assertEquals(response.getLastUpdated(), updated);
        Assert.assertEquals(response.getDescription(), "Description for name3E8");
    }

    @Test
    public void testSetters() {
        DataEntryResponse response = new DataEntryResponse();
        LocalDateTime creation = LocalDateTime.of(2023, 3, 1, 8, 0);
        LocalDateTime updated = LocalDateTime.of(2023, 4, 1, 8, 0);

        response.setState("stage");
        response.setCreationDate(creation);
        response.setLastUpdated(updated);
        response.setDescription("Description for name3E9");

        Assert.assertEquals(response.getState(), "stage");
        Assert.assertEquals(response.getCreationDate(), creation);
        Assert.assertEquals(response.getLastUpdated(), updated);
        Assert.assertEquals(response.getDescription(), "Description for name3E9");
    }

    @Test
    public void testEqualsAndHashCode() {
        LocalDateTime creation = LocalDateTime.of(2024, 1, 15, 10, 0);
        LocalDateTime updated = LocalDateTime.of(2024, 6, 20, 12, 0);
        DataEntryResponse r1 = new DataEntryResponse("live", creation, updated,
                "Description for name3E8");
        DataEntryResponse r2 = new DataEntryResponse("live", creation, updated,
                "Description for name3E8");

        Assert.assertEquals(r1, r2);
        Assert.assertEquals(r1.hashCode(), r2.hashCode());
    }

    @Test
    public void testNotEqual() {
        LocalDateTime creation = LocalDateTime.of(2024, 1, 15, 10, 0);
        LocalDateTime updated = LocalDateTime.of(2024, 6, 20, 12, 0);
        DataEntryResponse r1 = new DataEntryResponse("live", creation, updated,
                "Description for name3E8");
        DataEntryResponse r2 = new DataEntryResponse("dev", creation, updated,
                "Description for name3E9");

        Assert.assertNotEquals(r1, r2);
    }

    @Test
    public void testEqualsSameInstance() {
        LocalDateTime creation = LocalDateTime.of(2024, 1, 15, 10, 0);
        LocalDateTime updated = LocalDateTime.of(2024, 6, 20, 12, 0);
        DataEntryResponse response = new DataEntryResponse("live", creation, updated,
                "Description for name3E8");
        Assert.assertEquals(response, response);
    }

    @Test
    public void testEqualsNullAndDifferentType() {
        LocalDateTime creation = LocalDateTime.of(2024, 1, 15, 10, 0);
        LocalDateTime updated = LocalDateTime.of(2024, 6, 20, 12, 0);
        DataEntryResponse response = new DataEntryResponse("live", creation, updated,
                "Description for name3E8");
        Assert.assertNotEquals(response, null);
        Assert.assertNotEquals(response, "not a response");
    }
}
