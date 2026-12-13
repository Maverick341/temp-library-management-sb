package com.library.dtos;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
public class PriceUpdateRequest {
	
	@NotBlank(message = "Title is required")
    private String title;
	
	@NotNull(message = "price is required")
    @Positive(message = "price must be greater than 0") 
	Double newPrice;
}
