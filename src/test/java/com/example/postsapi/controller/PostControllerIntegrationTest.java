package com.example.postsapi.controller;

import com.example.postsapi.model.Post;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.test.web.client.TestRestTemplate;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;

import static org.assertj.core.api.Assertions.assertThat;

@SpringBootTest(webEnvironment = SpringBootTest.WebEnvironment.RANDOM_PORT)
class PostControllerIntegrationTest {

    @Autowired
    private TestRestTemplate restTemplate;

    @Test
    void getPostById_returnsRealDataFromExternalApi() {
        ResponseEntity<Post> response = restTemplate.getForEntity("/api/posts/1", Post.class);

        assertThat(response.getStatusCode()).isEqualTo(HttpStatus.OK);

        Post post = response.getBody();
        assertThat(post).isNotNull();
        assertThat(post.getId()).isEqualTo(1);
        assertThat(post.getUserId()).isNotNull();
        assertThat(post.getTitle()).isEqualTo("sunt aut facere repellat provident occaecati excepturi optio reprehenderit");
        assertThat(post.getBody()).isNotBlank();
    }

    @Test
    void getPostById_serviceAndControllerReturnConsistentData() {
        ResponseEntity<Post> response = restTemplate.getForEntity("/api/posts/1", Post.class);

        assertThat(response.getStatusCode()).isEqualTo(HttpStatus.OK);
        Post controllerPost = response.getBody();
        assertThat(controllerPost).isNotNull();
        assertThat(controllerPost.getId()).isEqualTo(1);
        assertThat(controllerPost.getUserId()).isEqualTo(1);
        assertThat(controllerPost.getTitle()).isInstanceOf(String.class);
        assertThat(controllerPost.getBody()).isInstanceOf(String.class);
    }

    @Test
    void getPostById_ControllerReturnExpectedObj() {
        Post expected = new Post(1, 1, "sunt aut facere repellat provident occaecati excepturi optio reprehenderit",
                "quia et suscipit\nsuscipit recusandae consequuntur expedita et cum\nreprehenderit molestiae ut ut quas totam\nnostrum rerum est autem sunt rem eveniet architecto");
        ResponseEntity<Post> response = restTemplate.getForEntity("/api/posts/1", Post.class);

        assertThat(response.getStatusCode()).isEqualTo(HttpStatus.OK);
        assertThat(response.getBody())
                .usingRecursiveComparison()
                .isEqualTo(expected);
    }
}
