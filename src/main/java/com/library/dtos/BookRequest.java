package com.library.dtos;

import java.time.LocalDate;
import com.library.entities.Category;
import com.library.entities.Status;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
public class BookRequest {

    @NotBlank(message = "Title is required")
    private String title;

    @NotBlank(message = "Author is required")
    private String author;

    @NotNull(message = "Price is required")
    @Positive(message = "Price must be positive")
    private Double price;

    @NotNull(message = "Category is required")
    private Category category;

    @NotNull(message = "Status is required")
    private Status status;

    @NotNull(message = "Published date is required")
    private LocalDate effectiveDate; // Matches BaseEntity's exact field name
}
