package com.example.demo.dto;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Getter;
import lombok.Setter;

@Getter @Setter
public class BookRequest {
    @NotBlank(message = "Title không được để trống")
    private String title;

    @NotBlank(message = "Tên tác giả không được trống")
    private String author;

    @NotNull(message = "Giá không được trống")
    @Min(value = 0, message = "Giá không được âm")
    private Double price;
}
