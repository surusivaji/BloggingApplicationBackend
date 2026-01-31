package org.siva.blog.controllers;

import java.io.IOException;
import java.io.InputStream;
import java.util.List;

import org.siva.blog.config.AppConstants;
import org.siva.blog.payload.ApiResponse;
import org.siva.blog.payload.PostDto;
import org.siva.blog.payload.PostResponse;
import org.siva.blog.services.IFileService;
import org.siva.blog.services.IPostService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.util.StreamUtils;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.multipart.MultipartFile;

import jakarta.servlet.http.HttpServletResponse;
import jakarta.validation.Valid;

@RestController
@RequestMapping("/blog")
public class PostController {
	
	@Autowired
	private IPostService postService;
	
	@Autowired
	private IFileService fileService;
	
	@Value("${project.image}")
	private String path;
	
	@PostMapping("/user/{userId}/category/{categoryId}/posts")
	public ResponseEntity<PostDto> addNewPost(@Valid @RequestBody PostDto postDto,
											  @PathVariable Integer userId, 
											  @PathVariable Integer categoryId) {
		PostDto post = postService.createPost(postDto, userId, categoryId);
		return new ResponseEntity<>(post, HttpStatus.CREATED);
	}
	
	@GetMapping("/user/{userId}/posts")
	public ResponseEntity<List<PostDto>> getPostsByUser(@PathVariable Integer userId) {
		List<PostDto> postDtos = postService.getPostsByUser(userId);
		return new ResponseEntity<>(postDtos, HttpStatus.OK);
	}
	
	@GetMapping("/category/{categoryId}/posts")
	public ResponseEntity<List<PostDto>> getPostsByCategory(@PathVariable Integer categoryId) {
		List<PostDto> postDtos = postService.getPostsByCategory(categoryId);
		return new ResponseEntity<>(postDtos, HttpStatus.OK);
	}
	
	@GetMapping("/posts")
	public ResponseEntity<PostResponse> getAllPosts(@RequestParam(defaultValue=AppConstants.PAGE_NUMBER, required=false)Integer pageNumber,
													@RequestParam(defaultValue=AppConstants.PAGE_SIZE, required=false) Integer pageSize,
													@RequestParam(defaultValue=AppConstants.SORT_BY, required=false) String sortBy,
													@RequestParam(defaultValue=AppConstants.SORT_DIRECTION, required=false) String sortDirection) {
		PostResponse postResponse = postService.getAllPosts(pageNumber, pageSize, sortBy, sortDirection);
		return new ResponseEntity<>(postResponse, HttpStatus.OK);
	}
	
	@GetMapping("/posts/{postId}")
	public ResponseEntity<PostDto> getPostById(@PathVariable Integer postId) {
		PostDto postDto = postService.getPostById(postId);
		return new ResponseEntity<>(postDto, HttpStatus.OK);
	}
	
	@PutMapping("/posts/{postId}")
	public ResponseEntity<PostDto> updatePost(@RequestBody PostDto postDto, @PathVariable Integer postId) {
		PostDto updatePost = postService.updatePost(postDto, postId);
		return new ResponseEntity<>(updatePost, HttpStatus.OK);
	}
	
	@DeleteMapping("/posts/{postId}")
	public ResponseEntity<ApiResponse> deletePost(@PathVariable Integer postId) {
		postService.deletePost(postId);
		return new ResponseEntity<>(new ApiResponse("Post deleted successfully !!", true), HttpStatus.OK);
	}
	
	@GetMapping("/posts/search/{keywords}")
	public ResponseEntity<List<PostDto>> searchPost(@PathVariable("keywords") String keyword) {
		List<PostDto> postDtos = postService.searchPosts(keyword);
		return new ResponseEntity<>(postDtos, HttpStatus.OK);
	}
	
	@PostMapping("/posts/image/upload/{postId}")
	public ResponseEntity<PostDto> uploadImage(@RequestParam("image") MultipartFile file,
											   @PathVariable Integer postId) throws IOException {
		PostDto postDto = postService.getPostById(postId);
		String uploadImage = fileService.uploadImage(path, file);
		postDto.setImageName(uploadImage);
		PostDto updatePost = postService.updatePost(postDto, postId);
		return new ResponseEntity<>(updatePost, HttpStatus.OK);
	}
	
	@GetMapping(value="/posts/image/{imageName}", produces=MediaType.IMAGE_JPEG_VALUE)
	public void viewImage(@PathVariable String imageName, HttpServletResponse response) throws IOException {
		InputStream inputStream = fileService.getInputStream(path, imageName);
		response.setContentType(MediaType.IMAGE_JPEG_VALUE);
		StreamUtils.copy(inputStream, response.getOutputStream());
	}

}
