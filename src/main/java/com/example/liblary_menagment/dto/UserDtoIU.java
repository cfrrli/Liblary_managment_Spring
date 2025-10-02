package com.example.liblary_menagment.dto;

import com.example.liblary_menagment.validation.OnCreate;
import com.example.liblary_menagment.validation.OnUptade;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
public class UserDtoIU {


    @NotNull(groups = {OnCreate.class}, message = "this area not be empty")
    @NotEmpty(groups = {OnCreate.class, OnUptade.class}, message = "this area not be empty or space")
    private String username;

    @NotNull(groups = {OnCreate.class}, message = "this area not be empty")
    @NotEmpty(groups = {OnCreate.class, OnUptade.class}, message = "this area not be empty or space")
    private String password;

    @Email(message = "you must write email")
    private String email;



}
