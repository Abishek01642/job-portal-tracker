package com.example.jobtracker;

import org.springframework.data.jpa.repository.JpaRepository;

public interface PostRepository extends JpaRepository<JobPost, Long> {
}