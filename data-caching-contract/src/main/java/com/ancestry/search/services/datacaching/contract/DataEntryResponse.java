package com.ancestry.search.services.datacaching.contract;

import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;
import java.time.LocalDateTime;
import java.util.Objects;

@JsonInclude(JsonInclude.Include.NON_NULL)
public class DataEntryResponse {

    @JsonProperty("state")
    private String state;

    @JsonProperty("creationDate")
    private LocalDateTime creationDate;

    @JsonProperty("lastUpdated")
    private LocalDateTime lastUpdated;

    @JsonProperty("description")
    private String description;

    public DataEntryResponse() {
    }

    public DataEntryResponse(String state, LocalDateTime creationDate, LocalDateTime lastUpdated,
            String description) {
        this.state = state;
        this.creationDate = creationDate;
        this.lastUpdated = lastUpdated;
        this.description = description;
    }

    public String getState() {
        return state;
    }

    public void setState(String state) {
        this.state = state;
    }

    public LocalDateTime getCreationDate() {
        return creationDate;
    }

    public void setCreationDate(LocalDateTime creationDate) {
        this.creationDate = creationDate;
    }

    public LocalDateTime getLastUpdated() {
        return lastUpdated;
    }

    public void setLastUpdated(LocalDateTime lastUpdated) {
        this.lastUpdated = lastUpdated;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof DataEntryResponse that)) return false;
        return Objects.equals(state, that.state) &&
                Objects.equals(creationDate, that.creationDate) &&
                Objects.equals(lastUpdated, that.lastUpdated) &&
                Objects.equals(description, that.description);
    }

    @Override
    public int hashCode() {
        return Objects.hash(state, creationDate, lastUpdated, description);
    }
}
