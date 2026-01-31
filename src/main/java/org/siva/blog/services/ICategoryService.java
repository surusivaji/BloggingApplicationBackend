package org.siva.blog.services;

import java.util.List;

import org.siva.blog.payload.CategoryDto;

public interface ICategoryService {
	
	CategoryDto createCategory(CategoryDto categoryDto);
	
	CategoryDto getCategoryById(Integer categoryId);
	
	List<CategoryDto> getAllCategories();
	
	CategoryDto updateCategory(CategoryDto categoryDto, Integer categoryId);
	
	void deleteCategory(Integer categoryId);

}
