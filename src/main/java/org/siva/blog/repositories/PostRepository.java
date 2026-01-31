package org.siva.blog.repositories;

import java.util.List;

import org.siva.blog.models.Category;
import org.siva.blog.models.Post;
import org.siva.blog.models.User;
import org.springframework.data.jpa.repository.JpaRepository;

public interface PostRepository extends JpaRepository<Post, Integer> {

	List<Post> findByUser(User user);
	
	List<Post> findByCategory(Category category);
	
	List<Post> findByTitleContainingIgnoreCase(String title);
	
}
