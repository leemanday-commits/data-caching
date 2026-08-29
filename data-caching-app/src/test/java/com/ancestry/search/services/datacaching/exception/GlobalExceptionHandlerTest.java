package com.ancestry.search.services.datacaching.exception;

import org.springframework.http.ResponseEntity;
import org.testng.Assert;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

public class GlobalExceptionHandlerTest {

    private GlobalExceptionHandler handler;

    @BeforeClass
    public void setUp() {
        handler = new GlobalExceptionHandler();
    }

    @Test
    public void testHandleResourceNotFound() {
        ResourceNotFoundException ex = new ResourceNotFoundException("Entry not found");
        ResponseEntity<ApiError> response = handler.handleResourceNotFound(ex);

        Assert.assertEquals(response.getStatusCode().value(), 404);
        Assert.assertNotNull(response.getBody());
        Assert.assertEquals(response.getBody().getMessage(), "Entry not found");
        Assert.assertEquals(response.getBody().getStatus(), 404);
    }

    @Test
    public void testHandleIllegalArgument() {
        IllegalArgumentException ex = new IllegalArgumentException("Bad input");
        ResponseEntity<ApiError> response = handler.handleIllegalArgument(ex);

        Assert.assertEquals(response.getStatusCode().value(), 400);
        Assert.assertNotNull(response.getBody());
        Assert.assertEquals(response.getBody().getMessage(), "Bad input");
        Assert.assertEquals(response.getBody().getStatus(), 400);
    }

    @Test
    public void testHandleGeneral() {
        Exception ex = new Exception("Something went wrong");
        ResponseEntity<ApiError> response = handler.handleGeneral(ex);

        Assert.assertEquals(response.getStatusCode().value(), 500);
        Assert.assertNotNull(response.getBody());
        Assert.assertEquals(response.getBody().getMessage(), "An internal server error occurred");
        Assert.assertEquals(response.getBody().getStatus(), 500);
    }
}
