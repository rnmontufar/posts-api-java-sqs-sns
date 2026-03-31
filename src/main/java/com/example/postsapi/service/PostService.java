package com.example.postsapi.service;

import com.example.postsapi.client.JsonPlaceholderClient;
import com.example.postsapi.exception.PostNotFoundException;
import com.example.postsapi.model.Post;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class PostService {

    private final JsonPlaceholderClient client;

    public PostService(JsonPlaceholderClient client) {
        this.client = client;
    }

    public List<Post> getAllPosts() {
        return client.fetchAllPosts();
    }

    public Post getPostById(int id) {
        validateId(id);
        return Optional.ofNullable(client.fetchPostById(id))
                .filter(post -> post.getId() != null)
                .orElseThrow(() -> new PostNotFoundException(id));
    }

    public Post createPost(Post post) {
        return client.createPost(post);
    }

    private void validateId(int id) {
        if (id <= 0) {
            throw new IllegalArgumentException("Post ID must be a positive number");
        }
    }
}
