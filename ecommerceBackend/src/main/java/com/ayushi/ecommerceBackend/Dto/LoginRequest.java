package com.ayushi.ecommerceBackend.Dto;

import lombok.Data;

@Data
public class LoginRequest {
    private String username;
    private String password;
}
