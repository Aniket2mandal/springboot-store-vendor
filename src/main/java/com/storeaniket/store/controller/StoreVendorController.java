package com.storeaniket.store.controller;

import com.storeaniket.store.dto.StoreVendorRequest;
import com.storeaniket.store.model.StoreVendor;
import com.storeaniket.store.service.StoreVendorService;
import jakarta.validation.Valid;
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
//    WHEN WE CREATE DTO WE HAVE TO WRITE DTO FILE NAME IN PARAMETER INSTEAD OF MODEL NAME
//    public String createStoreVendor(@Valid @RequestBody StoreVendor storeVendor) {
    public String createStoreVendor(@Valid @RequestBody StoreVendorRequest storeVendorRequest){
        return storeVendorService.createStoreVendor(storeVendorRequest);

    }

    @PutMapping("/update")
    public String updateStoreVendor(@Valid @RequestBody StoreVendorRequest storeVendorRequest) {
        return  storeVendorService.updateStoreVendor(storeVendorRequest);
    }

    @DeleteMapping("/{vendorId}")
    public String deleteStoreVendor(@PathVariable(value="vendorId") String vendorId) {
        return storeVendorService.deleteStoreVendor(vendorId);
    }



}
