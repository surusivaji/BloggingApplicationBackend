package org.siva.blog.repositories;

import java.util.List;

import org.siva.blog.models.Comment;
import org.siva.blog.models.Post;
import org.springframework.data.jpa.repository.JpaRepository;

public interface CommentRepository extends JpaRepository<Comment, Integer> {
	
	List<Comment> findByPost(Post post);

}
