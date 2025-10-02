package com.example.liblary_menagment.dto;

import com.example.liblary_menagment.enums.Role;
import lombok.AllArgsConstructor;
import lombok.Data;


@Data
@AllArgsConstructor
public class UserDto {
    private Long id;
    private String username;
    private String email;
}
