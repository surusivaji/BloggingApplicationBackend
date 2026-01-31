package org.siva.blog.payload;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@NoArgsConstructor
@AllArgsConstructor
@Setter
@Getter
public class CategoryDto {
	
	private Integer categoryId;
	
	@NotBlank(message="category title is required !!")
	@Size(min=4, message="minimum size of category size is 4.")
	private String categoryTitle;
	
	@NotBlank(message="category description is required")
	@Size(min=10, message="minimum size of category size is 10.")
	private String categoryDescription;

}
