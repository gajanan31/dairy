package com.vishal.dairy.security.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import org.springframework.security.core.GrantedAuthority;

import java.util.Collection;

@Data
@AllArgsConstructor
public class AuthResponseDto {

    private String token;
    private String username;
    private Collection<? extends GrantedAuthority> roles;

}
