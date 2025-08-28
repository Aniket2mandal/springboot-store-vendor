package com.storeaniket.store.service.impl;

import com.storeaniket.store.model.StoreVendor;
import com.storeaniket.store.repository.StoreVendorRepository;
import com.storeaniket.store.service.StoreVendorService;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class StoreVendorServiceimpl implements StoreVendorService {

//    WE HAVE TO MAKE INSTANCE OF REPOSITORY BECAUSE THE REPOSITORY IS THE ONE WHO TALK TO DATABASE
    StoreVendorRepository storeVendorRepository;

    public StoreVendorServiceimpl(StoreVendorRepository storeVendorRepository) {
        this.storeVendorRepository = storeVendorRepository;
    }

    @Override
    public String createStoreVendor(StoreVendor storeVendor) {
        storeVendorRepository.save(storeVendor);
        return "success";
    }

    @Override
    public String updateStoreVendor(StoreVendor storeVendor) {
        storeVendorRepository.save(storeVendor);
        return "success";
    }

    @Override
    public String deleteStoreVendor(String storeVendorId) {
    storeVendorRepository.deleteById(storeVendorId);
        return "success";
    }

    @Override
    public StoreVendor getStoreVendor(String storeVendorId) {

        return storeVendorRepository.findById(storeVendorId).get();
    }

    @Override
    public List<StoreVendor> getAllStoreVendors() {

        return storeVendorRepository.findAll();
    }
}
