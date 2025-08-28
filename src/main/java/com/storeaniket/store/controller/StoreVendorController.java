package com.storeaniket.store.controller;

import com.storeaniket.store.model.StoreVendor;
import com.storeaniket.store.service.StoreVendorService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/store")
public class StoreVendorController {
//    IT INTERACT WITH THE SERVICE
//    This is also called dependency injection
    StoreVendorService storeVendorService;

    public StoreVendorController(StoreVendorService storeVendorService) {
        this.storeVendorService = storeVendorService;
    }

    @GetMapping("/{vendorId}")
    public StoreVendor getVendorDetails(@PathVariable(value="vendorId") String vendorId) {
        return storeVendorService.getStoreVendor(vendorId);
    }

    @GetMapping
    public List<StoreVendor> getAllVendors() {
        return storeVendorService.getAllStoreVendors();
    }

    @PostMapping("/create")
    public String createStoreVendor(@RequestBody StoreVendor storeVendor) {
        return storeVendorService.createStoreVendor(storeVendor);
    }

    @PutMapping("/update")
    public String updateStoreVendor(@RequestBody StoreVendor storeVendor) {
        return  storeVendorService.updateStoreVendor(storeVendor);
    }

    @DeleteMapping("/{vendorId}")
    public String deleteStoreVendor(@PathVariable(value="vendorId") String vendorId) {
        return storeVendorService.deleteStoreVendor(vendorId);
    }



}
