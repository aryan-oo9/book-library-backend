package com.library.booklibrary.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class BookResponse {

    private Long id;
    private String title;
    private String author;
    private String genre;
    private String description;
    private String readingStatus;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;
}
