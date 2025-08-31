package com.storeaniket.store.service.impl;

import com.storeaniket.store.dto.StoreVendorRequest;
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
//    THIS IS ONLY USED WHEN WE DONT USE DTO
//    public String createStoreVendor(StoreVendorRequest storeVendor) {
//        storeVendorRepository.save(storeVendor);
//    FOR DTO
    public String createStoreVendor(StoreVendorRequest dto) {
        StoreVendor storeVendor = new StoreVendor();
        storeVendor.setStore_id(dto.getStore_id());
        storeVendor.setStore_name(dto.getStore_name());
        storeVendor.setStore_address(dto.getStore_address());
        storeVendor.setStore_phone(dto.getStore_phone());

        storeVendorRepository.save(storeVendor);
        return "success";
    }

    @Override
    public String updateStoreVendor(StoreVendorRequest dto) {
//        storeVendorRepository.save(storeVendor);
        StoreVendor storeVendor = new StoreVendor();
        storeVendor.setStore_id(dto.getStore_id());
        storeVendor.setStore_name(dto.getStore_name());
        storeVendor.setStore_address(dto.getStore_address());
        storeVendor.setStore_phone(dto.getStore_phone());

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
