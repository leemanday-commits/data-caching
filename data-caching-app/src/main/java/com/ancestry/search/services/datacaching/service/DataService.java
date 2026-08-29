package com.ancestry.search.services.datacaching.service;

import com.ancestry.search.services.datacaching.contract.DataEntryResponse;

public interface DataService {

    DataEntryResponse getEntry(String environment, String identifier);
}
