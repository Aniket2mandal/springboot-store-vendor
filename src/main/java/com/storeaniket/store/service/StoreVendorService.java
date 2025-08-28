package com.storeaniket.store.service;

import com.storeaniket.store.model.StoreVendor;

import java.util.List;

public interface StoreVendorService {
    public String createStoreVendor(StoreVendor storeVendor);
    public String updateStoreVendor(StoreVendor storeVendor);
    public String deleteStoreVendor(String storeVendorId);
    public StoreVendor getStoreVendor(String storeVendorId);
    public List<StoreVendor> getAllStoreVendors();
}
