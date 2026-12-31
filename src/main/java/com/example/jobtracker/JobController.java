package com.example.jobtracker;

import java.util.List;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/jobs")
public class JobController {
    private final JobRepository repo;

    public JobController(JobRepository repo) {
        this.repo = repo;
    }

    @GetMapping
    public List<JobApplication> all() {
        return repo.findAll();
    }

    @PostMapping
    public JobApplication add(@RequestBody JobApplication job) {
        return repo.save(job);
    }

    @PutMapping("/{id}")
    public JobApplication updateStatus(@PathVariable("id") Long id, @RequestParam("status") String status) {
        JobApplication job = repo.findById(id).orElseThrow();
        job.setStatus(status);
        return repo.save(job);
    }

    @DeleteMapping("/{id}")
    public void delete(@PathVariable("id") Long id) {
        repo.deleteById(id);
    }
}