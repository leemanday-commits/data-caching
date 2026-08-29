package com.ancestry.search.services.datacaching.contract;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.databind.SerializationFeature;
import com.fasterxml.jackson.datatype.jsr310.JavaTimeModule;
import java.time.LocalDateTime;
import org.testng.Assert;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

public class DataEntryRecordTest {

    private ObjectMapper objectMapper;

    @BeforeClass
    public void setUp() {
        objectMapper = new ObjectMapper();
        objectMapper.registerModule(new JavaTimeModule());
        objectMapper.disable(SerializationFeature.WRITE_DATES_AS_TIMESTAMPS);
    }

    @Test
    public void testConstructorAndGetters() {
        LocalDateTime creation = LocalDateTime.of(2024, 1, 15, 10, 0);
        LocalDateTime updated = LocalDateTime.of(2024, 6, 20, 12, 0);
        DataEntryRecord record = new DataEntryRecord(1000, "name3E8", "live", creation, updated,
                "Description for name3E8");

        Assert.assertEquals(record.getId(), 1000);
        Assert.assertEquals(record.getName(), "name3E8");
        Assert.assertEquals(record.getState(), "live");
        Assert.assertEquals(record.getCreationDate(), creation);
        Assert.assertEquals(record.getLastUpdated(), updated);
        Assert.assertEquals(record.getDescription(), "Description for name3E8");
    }

    @Test
    public void testSetters() {
        DataEntryRecord record = new DataEntryRecord();
        LocalDateTime creation = LocalDateTime.of(2023, 3, 1, 8, 0);
        LocalDateTime updated = LocalDateTime.of(2023, 4, 1, 8, 0);

        record.setId(1001);
        record.setName("name3E9");
        record.setState("stage");
        record.setCreationDate(creation);
        record.setLastUpdated(updated);
        record.setDescription("Description for name3E9");

        Assert.assertEquals(record.getId(), 1001);
        Assert.assertEquals(record.getName(), "name3E9");
        Assert.assertEquals(record.getState(), "stage");
        Assert.assertEquals(record.getCreationDate(), creation);
        Assert.assertEquals(record.getLastUpdated(), updated);
        Assert.assertEquals(record.getDescription(), "Description for name3E9");
    }

    @Test
    public void testEqualsAndHashCode() {
        LocalDateTime creation = LocalDateTime.of(2024, 1, 15, 10, 0);
        LocalDateTime updated = LocalDateTime.of(2024, 6, 20, 12, 0);
        DataEntryRecord record1 = new DataEntryRecord(1000, "name3E8", "live", creation, updated,
                "Description for name3E8");
        DataEntryRecord record2 = new DataEntryRecord(1000, "name3E8", "live", creation, updated,
                "Description for name3E8");

        Assert.assertEquals(record1, record2);
        Assert.assertEquals(record1.hashCode(), record2.hashCode());
    }

    @Test
    public void testNotEqual() {
        LocalDateTime creation = LocalDateTime.of(2024, 1, 15, 10, 0);
        LocalDateTime updated = LocalDateTime.of(2024, 6, 20, 12, 0);
        DataEntryRecord record1 = new DataEntryRecord(1000, "name3E8", "live", creation, updated,
                "Description for name3E8");
        DataEntryRecord record2 = new DataEntryRecord(1001, "name3E9", "dev", creation, updated,
                "Description for name3E9");

        Assert.assertNotEquals(record1, record2);
    }

    @Test
    public void testEqualsSameInstance() {
        LocalDateTime creation = LocalDateTime.of(2024, 1, 15, 10, 0);
        LocalDateTime updated = LocalDateTime.of(2024, 6, 20, 12, 0);
        DataEntryRecord record = new DataEntryRecord(1000, "name3E8", "live", creation, updated,
                "Description for name3E8");
        Assert.assertEquals(record, record);
    }

    @Test
    public void testEqualsNullAndDifferentType() {
        LocalDateTime creation = LocalDateTime.of(2024, 1, 15, 10, 0);
        LocalDateTime updated = LocalDateTime.of(2024, 6, 20, 12, 0);
        DataEntryRecord record = new DataEntryRecord(1000, "name3E8", "live", creation, updated,
                "Description for name3E8");
        Assert.assertNotEquals(record, null);
        Assert.assertNotEquals(record, "not a record");
    }

    @Test
    public void testJsonSerialization() throws Exception {
        LocalDateTime creation = LocalDateTime.of(2024, 1, 15, 10, 0);
        LocalDateTime updated = LocalDateTime.of(2024, 6, 20, 12, 0);
        DataEntryRecord record = new DataEntryRecord(1000, "name3E8", "live", creation, updated,
                "Description for name3E8");

        String json = objectMapper.writeValueAsString(record);
        Assert.assertTrue(json.contains("\"id\":1000"));
        Assert.assertTrue(json.contains("\"name\":\"name3E8\""));
        Assert.assertTrue(json.contains("\"state\":\"live\""));
        Assert.assertTrue(json.contains("\"description\":\"Description for name3E8\""));
    }

    @Test
    public void testJsonDeserialization() throws Exception {
        String json = "{\"id\":1000,\"name\":\"name3E8\",\"state\":\"live\","
                + "\"creationDate\":\"2024-01-15T10:00:00\","
                + "\"lastUpdated\":\"2024-06-20T12:00:00\","
                + "\"description\":\"Description for name3E8\"}";

        DataEntryRecord record = objectMapper.readValue(json, DataEntryRecord.class);
        Assert.assertEquals(record.getId(), 1000);
        Assert.assertEquals(record.getName(), "name3E8");
        Assert.assertEquals(record.getState(), "live");
        Assert.assertEquals(record.getDescription(), "Description for name3E8");
    }
}
