package com.aharamOps.aaharaops_backend.dto;

import lombok.*;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor

public class RestaurantRequest {
    
    private String name;

    private String ownerName;

    // detailed address fields
    private String addressLine;
    private String location;
    private String district;
    private String state;
    private String postalCode;

    private String contactNumber;

    private String email;

}
