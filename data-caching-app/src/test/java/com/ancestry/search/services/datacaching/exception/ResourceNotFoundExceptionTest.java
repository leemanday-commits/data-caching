package com.ancestry.search.services.datacaching.exception;

import org.testng.Assert;
import org.testng.annotations.Test;

public class ResourceNotFoundExceptionTest {

    @Test
    public void testMessage() {
        ResourceNotFoundException ex = new ResourceNotFoundException("Entry not found");
        Assert.assertEquals(ex.getMessage(), "Entry not found");
    }
}
