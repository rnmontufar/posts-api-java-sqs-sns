package com.example.postsapi.exception;

public class PostNotFoundException extends RuntimeException {

    public PostNotFoundException(int id) {
        super("Post not found with id: " + id);
    }
}
