package com.ecommerce.project.payload;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class AddressDTO {
    private Long addressId;     // Unique ID
    private String street;      // Street name
    private String buildingName;// Building/Apartment name
    private String city;        // City
    private String state;       // State
    private String country;     // Country
    private String pinCode;     // Postal Code
}
