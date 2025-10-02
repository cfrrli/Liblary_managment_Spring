package com.example.liblary_menagment.dto;

import com.example.liblary_menagment.validation.OnCreate;
import com.example.liblary_menagment.validation.OnUptade;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
public class BookDto {
    private Long id;

    @NotNull(groups = {OnCreate.class}, message = "this area not be empty")
    @NotEmpty(groups = {OnCreate.class, OnUptade.class}, message = "this area not be empty or space")
    private String title;

    @NotNull(groups = {OnCreate.class}, message = "this area not be empty or space")
    @NotEmpty(groups = {OnCreate.class, OnUptade.class}, message = "this area not be empty or space")
    private String author;
}
