package com.example.postsapi.client;

import com.example.postsapi.model.Post;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;
import org.springframework.web.client.RestTemplate;

import java.util.Arrays;
import java.util.List;

@Component
public class JsonPlaceholderClient {

    private final RestTemplate restTemplate;
    private final String baseUrl;

    public JsonPlaceholderClient(RestTemplate restTemplate,
                                 @Value("${external.api.base-url}") String baseUrl) {
        this.restTemplate = restTemplate;
        this.baseUrl = baseUrl;
    }

    public List<Post> fetchAllPosts() {
        Post[] posts = restTemplate.getForObject(baseUrl + "/posts", Post[].class);
        return posts != null ? Arrays.asList(posts) : List.of();
    }

    public Post fetchPostById(int id) {
        return restTemplate.getForObject(baseUrl + "/posts/{id}", Post.class, id);
    }

    public Post createPost(Post post) {
        return restTemplate.postForObject(baseUrl + "/posts", post, Post.class);
    }
}
