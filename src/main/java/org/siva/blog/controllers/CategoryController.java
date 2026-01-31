package org.siva.blog.controllers;

import java.util.List;

import org.siva.blog.payload.ApiResponse;
import org.siva.blog.payload.CategoryDto;
import org.siva.blog.services.ICategoryService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/blog/categories")
public class CategoryController {
	
	@Autowired
	private ICategoryService categoryService;
	
	@PostMapping("/")
	public ResponseEntity<CategoryDto> saveCategory(@Valid @RequestBody CategoryDto categoryDto) {
		CategoryDto save = categoryService.createCategory(categoryDto);
		return new ResponseEntity<>(save, HttpStatus.CREATED);
	}
	
	@GetMapping("/{id}")
	public ResponseEntity<CategoryDto> getCategoryById(@PathVariable("id") Integer categoryId) {
		CategoryDto categoryDto = categoryService.getCategoryById(categoryId);
		return new ResponseEntity<>(categoryDto, HttpStatus.OK);
	}
	
	@GetMapping("/")
	public ResponseEntity<List<CategoryDto>> getAllCategories() {
		List<CategoryDto> categoryDtos = categoryService.getAllCategories();
		return new ResponseEntity<>(categoryDtos, HttpStatus.OK);
	}
	
	@PutMapping("/{id}")
	public ResponseEntity<CategoryDto> updateCategory(@Valid @RequestBody CategoryDto categoryDto, @PathVariable("id") Integer categoryId) {
		CategoryDto updateCategory = categoryService.updateCategory(categoryDto, categoryId);
		return new ResponseEntity<>(updateCategory, HttpStatus.OK);
	}
	
	@DeleteMapping("/{id}")
	public ResponseEntity<ApiResponse> deleteCategory(@PathVariable("id") Integer categoryId) {
		categoryService.deleteCategory(categoryId);
		return new ResponseEntity<>(new ApiResponse("Category deleted successfully !!", true), HttpStatus.OK);
	}

}
