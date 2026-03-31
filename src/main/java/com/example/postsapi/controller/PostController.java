package com.example.postsapi.controller;

import com.example.postsapi.model.Post;
import com.example.postsapi.service.ApiCallLogService;
import com.example.postsapi.service.PostService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/api/posts")
public class PostController {

    private final PostService postService;
    private final ApiCallLogService apiCallLogService;

    public PostController(PostService postService, ApiCallLogService apiCallLogService) {
        this.postService = postService;
        this.apiCallLogService = apiCallLogService;
    }

    @GetMapping
    public ResponseEntity<List<Post>> getAllPosts() {
        ResponseEntity<List<Post>> response = ResponseEntity.ok(postService.getAllPosts());
        apiCallLogService.log("/api/posts", "GET", response.getStatusCode().value());
        return response;
    }

    @GetMapping("/{id}")
    public ResponseEntity<Post> getPostById(@PathVariable int id) {
        ResponseEntity<Post> response = ResponseEntity.ok(postService.getPostById(id));
        apiCallLogService.log("/api/posts/" + id, "GET", response.getStatusCode().value());
        return response;
    }

    @PostMapping
    public ResponseEntity<Post> createPost(@RequestBody Post post) {
        ResponseEntity<Post> response = ResponseEntity.status(HttpStatus.CREATED).body(postService.createPost(post));
        apiCallLogService.log("/api/posts", "POST", response.getStatusCode().value());
        return response;
    }
}
