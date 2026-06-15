package com.example.demo.response;

import com.example.demo.entity.BookStatus;
import lombok.*;

@Setter @Getter
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class BookResponse {
    private Long id;
    private String title;
    private String author;
    private Double price;
    private BookStatus status;
}
