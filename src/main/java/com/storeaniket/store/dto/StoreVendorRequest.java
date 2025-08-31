package com.storeaniket.store.dto;


import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;
import jdk.jfr.DataAmount;
import lombok.Data;
import org.hibernate.validator.constraints.Length;

@Data
public class StoreVendorRequest {

 @NotBlank(message = "Id is required")

 private String store_id;
@NotBlank(message="Name is required")
@Length(min = 3,max=100)
 private String store_name;
@NotBlank(message="Address cannot be nul")
 private String store_address;
@NotBlank(message="Phone cannot be null")
@Pattern(regexp = "(\\+977|0)?98\\d{8}$", message = "Invalid Nepal phone number")
 private String store_phone;
}
