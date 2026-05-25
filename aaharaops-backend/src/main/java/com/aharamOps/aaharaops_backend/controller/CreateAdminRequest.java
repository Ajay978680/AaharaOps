package com.aharamOps.aaharaops_backend.controller;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class CreateAdminRequest {
    
    private String name;
    private String email;
    private String password;
}
