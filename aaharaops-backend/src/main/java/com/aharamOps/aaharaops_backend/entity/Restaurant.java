package com.aharamOps.aaharaops_backend.entity;

import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDateTime;


@Entity
@Table(name="restaurants")
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class Restaurant {
    
    @Id
    @GeneratedValue(strategy=GenerationType.IDENTITY)
    private Long id;

    private String name;

    private String ownerName;

    @Column(unique=true)
    private String email;

    // consumer-facing address fields
    private String address;
    private String addressLine;
    private String location;
    private String district;
    private String state;
    private String postalCode;

    private String contactNumber;

    private LocalDateTime createdAt;
}
