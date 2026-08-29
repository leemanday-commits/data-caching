package com.ancestry.search.services.datacaching.exception;

import java.time.LocalDateTime;
import org.testng.Assert;
import org.testng.annotations.Test;

public class ApiErrorTest {

    @Test
    public void testConstructorAndGetters() {
        ApiError error = new ApiError(404, "Not found");
        Assert.assertEquals(error.getStatus(), 404);
        Assert.assertEquals(error.getMessage(), "Not found");
        Assert.assertNotNull(error.getTimestamp());
    }

    @Test
    public void testSetters() {
        ApiError error = new ApiError(200, "OK");
        LocalDateTime ts = LocalDateTime.of(2024, 1, 1, 0, 0);
        error.setStatus(500);
        error.setMessage("Error");
        error.setTimestamp(ts);

        Assert.assertEquals(error.getStatus(), 500);
        Assert.assertEquals(error.getMessage(), "Error");
        Assert.assertEquals(error.getTimestamp(), ts);
    }

    @Test
    public void testEqualsAndHashCode() {
        ApiError e1 = new ApiError(404, "Not found");
        ApiError e2 = new ApiError(404, "Not found");
        Assert.assertEquals(e1, e2);
        Assert.assertEquals(e1.hashCode(), e2.hashCode());
    }

    @Test
    public void testNotEqual() {
        ApiError e1 = new ApiError(404, "Not found");
        ApiError e2 = new ApiError(500, "Server error");
        Assert.assertNotEquals(e1, e2);
    }

    @Test
    public void testEqualsSameInstance() {
        ApiError error = new ApiError(404, "Not found");
        Assert.assertEquals(error, error);
    }

    @Test
    public void testEqualsNullAndDifferentType() {
        ApiError error = new ApiError(404, "Not found");
        Assert.assertNotEquals(error, null);
        Assert.assertNotEquals(error, "not an error");
    }
}
