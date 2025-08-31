package com.storeaniket.store.service;

import com.storeaniket.store.dto.StoreVendorRequest;
import com.storeaniket.store.model.StoreVendor;

import java.util.List;

public interface StoreVendorService {
    public String createStoreVendor(StoreVendorRequest storeVendorRequest);
    public String updateStoreVendor(StoreVendorRequest storeVendorRequest);
    public String deleteStoreVendor(String storeVendorId);
    public StoreVendor getStoreVendor(String storeVendorId);
    public List<StoreVendor> getAllStoreVendors();
}
