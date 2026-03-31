package com.example.postsapi.controller;

import com.example.postsapi.model.Post;
import com.example.postsapi.service.ApiCallLogService;
import com.example.postsapi.service.PostService;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;

import java.util.List;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.eq;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@WebMvcTest(PostController.class)
class PostControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @Autowired
    private ObjectMapper objectMapper;

    @MockBean
    private PostService postService;

    @MockBean
    private ApiCallLogService apiCallLogService;

    @Test
    void getAllPosts_returnsListOfPosts() throws Exception {
        List<Post> posts = List.of(
                new Post(1, 1, "Title One", "Body one"),
                new Post(2, 1, "Title Two", "Body two")
        );
        when(postService.getAllPosts()).thenReturn(posts);

        mockMvc.perform(get("/api/posts"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.length()").value(2))
                .andExpect(jsonPath("$[0].id").value(1))
                .andExpect(jsonPath("$[1].id").value(2));

        verify(apiCallLogService).log("/api/posts", "GET", 201);
    }

    @Test
    void getPostById_returnsPost() throws Exception {
        Post post = new Post(1, 1, "Title One", "Body one");
        when(postService.getPostById(1)).thenReturn(post);

        mockMvc.perform(get("/api/posts/1"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.id").value(1))
                .andExpect(jsonPath("$.title").value("Title One"));

        verify(apiCallLogService).log("/api/posts/1", "GET", 200);
    }

    @Test
    void createPost_returnsCreatedPost() throws Exception {
        Post input = new Post(null, 1, "New Post", "New body");
        Post created = new Post(101, 1, "New Post", "New body");
        when(postService.createPost(any(Post.class))).thenReturn(created);

        mockMvc.perform(post("/api/posts")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(input)))
                .andExpect(status().isCreated())
                .andExpect(jsonPath("$.id").value(101))
                .andExpect(jsonPath("$.title").value("New Post"));

        verify(apiCallLogService).log(eq("/api/posts"), eq("POST"), eq(200));
    }
}
