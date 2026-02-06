package com.library.booklibrary.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class BookRequest {

    @NotBlank(message = "Title is required")
    @Size(max = 200, message = "Title must not exceed 200 characters")
    private String title;

    @NotBlank(message = "Author is required")
    @Size(max = 100, message = "Author must not exceed 100 characters")
    private String author;

    @Size(max = 50, message = "Genre must not exceed 50 characters")
    private String genre;

    @Size(max = 1000, message = "Description must not exceed 1000 characters")
    private String description;

    private String readingStatus; // "reading", "completed", "to-read"
}