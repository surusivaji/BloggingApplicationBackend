package org.siva.blog.services;

import java.util.List;

import org.siva.blog.payload.PostDto;
import org.siva.blog.payload.PostResponse;

public interface IPostService {
	
	PostDto createPost(PostDto postDto, Integer userId, Integer categoryId);
	
	PostDto getPostById(Integer postId);
	
	PostResponse getAllPosts(Integer pageNumber, Integer pageSize, String sortBy, String sortDirection);
	
	PostDto updatePost(PostDto postDto, Integer postId);
	
	void deletePost(Integer postId);
	
	List<PostDto> getPostsByUser(Integer userId);
	
	List<PostDto> getPostsByCategory(Integer categoryId);
	
	List<PostDto> searchPosts(String keyword);
	

}
