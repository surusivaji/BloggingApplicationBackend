package org.siva.blog.services.impl;


import java.util.List;
import java.util.stream.Collectors;

import org.modelmapper.ModelMapper;
import org.siva.blog.exceptions.ResourceNotFoundException;
import org.siva.blog.models.Comment;
import org.siva.blog.models.Post;
import org.siva.blog.payload.CommentDto;
import org.siva.blog.repositories.CommentRepository;
import org.siva.blog.repositories.PostRepository;
import org.siva.blog.services.ICommentService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class ICommentServiceImpl implements ICommentService {
	
	@Autowired
	private CommentRepository commentRepository;
	
	@Autowired
	private PostRepository postRepository;
	
	@Autowired
	private ModelMapper modelMapper;

	@Override
	public CommentDto createComment(CommentDto commentDto, Integer postId) {
		Post post = postRepository.findById(postId).orElseThrow(()-> new ResourceNotFoundException("Post", "post id", postId));
		Comment comment = modelMapper.map(commentDto, Comment.class);
		comment.setPost(post);
		Comment saveComment = commentRepository.save(comment);
		return modelMapper.map(saveComment, CommentDto.class);
	}
	
	@Override
	public List<CommentDto> getCommentByPost(Integer postId) {
		Post post = postRepository.findById(postId).orElseThrow(()-> new ResourceNotFoundException("Post", "Post id", postId));
		List<Comment> comments = commentRepository.findByPost(post);
		List<CommentDto> commentDtos = comments.stream().map(comment -> modelMapper.map(comments, CommentDto.class)).collect(Collectors.toList());
		return commentDtos;
	}

	@Override
	public void deleteComment(Integer commentId) {
		Comment comment = commentRepository.findById(commentId).orElseThrow(()-> new ResourceNotFoundException("Comment", "comment id", commentId));
		commentRepository.delete(comment);
	}

}
