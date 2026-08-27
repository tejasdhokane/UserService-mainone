package com.example.UserService.security.services;

import org.springframework.security.core.GrantedAuthority;

import com.example.UserService.models.Role;

public class CustomGrantedAuthority implements GrantedAuthority {

    private String authority;

    public CustomGrantedAuthority(Role role) {
        this.authority = role.getName();
    }
    @Override
    public String getAuthority() {
        return authority;
    }


}


