package com.example.jobtracker;

import java.util.List;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/posts")
public class PostController {
    private final PostRepository repo;

    public PostController(PostRepository repo) {
        this.repo = repo;
    }

    @GetMapping
    public List<JobPost> all() {
        return repo.findAll();
    }

    @PostMapping
    public JobPost add(@RequestBody JobPost post) {
        return repo.save(post);
    }
}