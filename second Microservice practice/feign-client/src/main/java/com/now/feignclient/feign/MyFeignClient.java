package com.now.feignclient.feign;

import com.now.feignclient.DTO.Post;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;

import java.util.List;
// Feign is a declarative REST client
@FeignClient(value = "myFeign",url = "https://jsonplaceholder.typicode.com")
public interface MyFeignClient {

    @GetMapping("/posts/{id}")
    Post getPostById(@PathVariable("id") int id);

    @GetMapping("/posts")
    List<Post> getAllPosts();

    @PostMapping("/posts")
    Post createPost(Post post);

    @DeleteMapping("/posts/{id}")
    Post deletePost(@PathVariable int id);
}