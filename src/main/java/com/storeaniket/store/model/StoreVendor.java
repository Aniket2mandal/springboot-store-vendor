package com.storeaniket.store.model;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name="store_vendor_detail")
public class StoreVendor {
    @Id
    private String store_id;
    private String store_name;
    private String store_address;
    private String store_phone;

    public StoreVendor(){

    }
    public StoreVendor(String store_id, String store_name, String store_address, String store_phone){
        this.store_id = store_id;
        this.store_name = store_name;
        this.store_address = store_address;
        this.store_phone = store_phone;
    }

    public String getStore_id() {
        return store_id;
    }

    public void setStore_id(String store_id) {
        this.store_id = store_id;
    }

    public String getStore_name() {
        return store_name;
    }

    public void setStore_name(String store_name) {
        this.store_name = store_name;
    }

    public String getStore_address() {
        return store_address;
    }

    public void setStore_address(String store_address) {
        this.store_address = store_address;
    }

    public String getStore_phone() {
        return store_phone;
    }

    public void setStore_phone(String store_phone) {
        this.store_phone = store_phone;
    }
}
