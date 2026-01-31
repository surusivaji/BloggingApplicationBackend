package org.siva.blog.services;

import java.util.List;

import org.siva.blog.payload.CommentDto;

public interface ICommentService {
	
	CommentDto createComment(CommentDto commentDto, Integer postId);
	
	List<CommentDto> getCommentByPost(Integer postId);
	
	void deleteComment(Integer commentId);

}
