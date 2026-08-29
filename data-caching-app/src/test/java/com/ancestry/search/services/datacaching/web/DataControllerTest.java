package com.ancestry.search.services.datacaching.web;

import com.ancestry.search.services.datacaching.contract.DataEntryResponse;
import com.ancestry.search.services.datacaching.exception.ResourceNotFoundException;
import com.ancestry.search.services.datacaching.service.DataService;
import java.time.LocalDateTime;
import org.mockito.Mockito;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.http.MediaType;
import org.springframework.test.context.testng.AbstractTestNGSpringContextTests;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.request.MockMvcRequestBuilders;
import org.springframework.test.web.servlet.result.MockMvcResultMatchers;
import org.testng.annotations.Test;

@WebMvcTest(DataController.class)
public class DataControllerTest extends AbstractTestNGSpringContextTests {

    @Autowired
    private MockMvc mockMvc;

    @MockBean
    private DataService dataService;

    @Test
    public void testGetEntryById() throws Exception {
        LocalDateTime creation = LocalDateTime.of(2024, 1, 15, 10, 0);
        LocalDateTime updated = LocalDateTime.of(2024, 6, 20, 12, 0);
        DataEntryResponse response = new DataEntryResponse("live", creation, updated,
                "Description for name3E8");

        Mockito.when(dataService.getEntry("live", "1000")).thenReturn(response);

        mockMvc.perform(MockMvcRequestBuilders
                        .get("/v1/metadata/collection/live/1000/collection_vitals")
                        .accept(MediaType.APPLICATION_JSON))
                .andExpect(MockMvcResultMatchers.status().isOk())
                .andExpect(MockMvcResultMatchers.jsonPath("$.state").value("live"))
                .andExpect(MockMvcResultMatchers.jsonPath("$.description")
                        .value("Description for name3E8"));
    }

    @Test
    public void testGetEntryByName() throws Exception {
        LocalDateTime creation = LocalDateTime.of(2024, 1, 15, 10, 0);
        LocalDateTime updated = LocalDateTime.of(2024, 6, 20, 12, 0);
        DataEntryResponse response = new DataEntryResponse("live", creation, updated,
                "Description for name3E8");

        Mockito.when(dataService.getEntry("live", "name3E8")).thenReturn(response);

        mockMvc.perform(MockMvcRequestBuilders
                        .get("/v1/metadata/collection/live/name3E8/collection_vitals")
                        .accept(MediaType.APPLICATION_JSON))
                .andExpect(MockMvcResultMatchers.status().isOk())
                .andExpect(MockMvcResultMatchers.jsonPath("$.state").value("live"));
    }

    @Test
    public void testGetEntryNotFoundReturns404() throws Exception {
        Mockito.when(dataService.getEntry("live", "9999"))
                .thenThrow(new ResourceNotFoundException("No entry found"));

        mockMvc.perform(MockMvcRequestBuilders
                        .get("/v1/metadata/collection/live/9999/collection_vitals")
                        .accept(MediaType.APPLICATION_JSON))
                .andExpect(MockMvcResultMatchers.status().isNotFound());
    }
}
