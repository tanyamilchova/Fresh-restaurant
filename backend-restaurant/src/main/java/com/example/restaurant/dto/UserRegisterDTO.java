package com.example.restaurant.dto;

import com.example.restaurant.enums.UserRole;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Setter
@Getter
@AllArgsConstructor
@NoArgsConstructor
public class UserRegisterDTO {

    private String firstName;
    private String lastName;
    private String email;
    private UserRole role;
    private String password;
}
