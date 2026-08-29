package com.ancestry.search.services.datacaching.web;

import com.ancestry.search.services.datacaching.contract.DataEntryResponse;
import com.ancestry.search.services.datacaching.exception.ApiError;
import com.ancestry.search.services.datacaching.service.DataService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/v1/metadata")
@Tag(name = "Data Caching", description = "Data caching endpoints for retrieving cached data entries.")
public class DataController {

    private final DataService dataService;

    public DataController(DataService dataService) {
        this.dataService = dataService;
    }

    @Operation(
            summary = "Get data entry by environment and identifier",
            description = "Returns the cached data entry for the given environment and identifier. "
                    + "The identifier can be either the numeric id or the string name.")
    @GetMapping(
            path = "/collection/{environment}/{identifier}/collection_vitals",
            produces = {MediaType.APPLICATION_JSON_VALUE})
    @ApiResponses({
        @ApiResponse(
                responseCode = "200",
                description = "Success",
                content = @Content(schema = @Schema(implementation = DataEntryResponse.class))),
        @ApiResponse(
                responseCode = "400",
                description = "Bad Request",
                content = @Content(schema = @Schema(implementation = ApiError.class))),
        @ApiResponse(
                responseCode = "404",
                description = "Not Found",
                content = @Content(schema = @Schema(implementation = ApiError.class))),
        @ApiResponse(
                responseCode = "500",
                description = "Server Error",
                content = @Content(schema = @Schema(implementation = ApiError.class)))
    })
    public ResponseEntity<DataEntryResponse> getEntry(
            @Parameter(description = "The environment (dev, stage, live)", example = "live")
            @PathVariable String environment,
            @Parameter(description = "The numeric id or name of the entry", example = "1000")
            @PathVariable String identifier) {
        DataEntryResponse response = dataService.getEntry(environment, identifier);
        return ResponseEntity.ok(response);
    }
}
