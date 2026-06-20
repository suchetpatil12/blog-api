package com.blogapi.service;

import com.blogapi.exception.ResourceNotFoundException;
import com.blogapi.model.dto.CommentRequest;
import com.blogapi.model.dto.CommentResponse;
import com.blogapi.model.entity.Comment;
import com.blogapi.model.entity.Post;
import com.blogapi.repository.CommentRepository;
import com.blogapi.repository.PostRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@RequiredArgsConstructor
@Transactional
public class CommentService {

    private final CommentRepository commentRepository;
    private final PostRepository postRepository;

    // Get comments by post
    public List<CommentResponse> getCommentsByPost(Long postId) {

        return commentRepository.findByPostId(postId)
                .stream()
                .map(this::mapToResponse)
                .toList();
    }

    // Create comment
    public CommentResponse createComment(CommentRequest request) {

        Post post = postRepository.findById(request.getPostId())
                .orElseThrow(() ->
                        new ResourceNotFoundException(
                                "Post not found with id: " + request.getPostId()));

        Comment comment = Comment.builder()
                .content(request.getContent())
                .author(request.getAuthor())
                .post(post)
                .build();

        return mapToResponse(commentRepository.save(comment));
    }

    // Update comment
    public CommentResponse updateComment(Long id, CommentRequest request) {

        Comment comment = commentRepository.findById(id)
                .orElseThrow(() ->
                        new ResourceNotFoundException(
                                "Comment not found with id: " + id));

        comment.setContent(request.getContent());
        comment.setAuthor(request.getAuthor());

        return mapToResponse(commentRepository.save(comment));
    }

    // Delete comment
    public void deleteComment(Long id) {

        Comment comment = commentRepository.findById(id)
                .orElseThrow(() ->
                        new ResourceNotFoundException(
                                "Comment not found with id: " + id));

        commentRepository.delete(comment);
    }

    // Entity -> DTO Mapping
    private CommentResponse mapToResponse(Comment comment) {

        return CommentResponse.builder()
                .id(comment.getId())
                .content(comment.getContent())
                .author(comment.getAuthor())
                .postId(comment.getPost().getId())
                .createdAt(comment.getCreatedAt())
                .build();
    }
}