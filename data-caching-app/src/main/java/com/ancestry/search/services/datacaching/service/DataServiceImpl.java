package com.ancestry.search.services.datacaching.service;

import com.ancestry.search.services.datacaching.contract.DataEntryRecord;
import com.ancestry.search.services.datacaching.contract.DataEntryResponse;
import com.ancestry.search.services.datacaching.exception.ResourceNotFoundException;
import com.ancestry.search.services.datacaching.provider.DataCache;
import java.util.Optional;
import org.springframework.stereotype.Service;

@Service
public class DataServiceImpl implements DataService {

    private final DataCache dataCache;

    public DataServiceImpl(DataCache dataCache) {
        this.dataCache = dataCache;
    }

    @Override
    public DataEntryResponse getEntry(String environment, String identifier) {
        Optional<DataEntryRecord> record = dataCache.findByIdentifier(environment, identifier);
        if (record.isEmpty()) {
            throw new ResourceNotFoundException(
                    String.format("No entry found for identifier '%s' in environment '%s'",
                            identifier, environment));
        }
        DataEntryRecord r = record.get();
        return new DataEntryResponse(r.getState(), r.getCreationDate(), r.getLastUpdated(),
                r.getDescription());
    }
}
