package com.example.demo.dto;

import jakarta.validation.constraints.Min;
import lombok.Getter;
import lombok.Setter;

@Getter @Setter
public class BookPatchRequest {
    private String title;

    private String author;

    @Min(value = 0, message = "Giá phải lơn hơn 0")
    private Double price;
}
