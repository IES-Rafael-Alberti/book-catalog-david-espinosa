package com.example.catalog.dto;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;

public record BookRequestDTO(
    @NotBlank(message = "ISBN cannot be blank")
    String isbn,

    @NotBlank(message = "Title cannot be blank")
    String title,

    @NotBlank(message = "Author cannot be blank")
    String author,

    @Min(value = 0, message = "Year must be greater than or equal to 0")
    int year
) {}