package com.now.feignclient.controller;

import com.now.feignclient.DTO.Post;
import com.now.feignclient.feign.MyFeignClient;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/my")
public class MyController {

    @Autowired
    private MyFeignClient myFeignClient;

    @GetMapping("/post/{id}")
    public Post getPostById(@PathVariable("id") int id){
        return myFeignClient.getPostById(id);
    }

    @GetMapping("/allposts")
    public List<Post> getAllPosts(){
        return myFeignClient.getAllPosts();
    }

    @PostMapping("/post")
    public Post createPost(@RequestBody Post post){
        return myFeignClient.createPost(post);
    }

    @DeleteMapping("/delete/{id}")
    public Post deletePost(@PathVariable int id){
        return myFeignClient.deletePost(id);
    }

}
