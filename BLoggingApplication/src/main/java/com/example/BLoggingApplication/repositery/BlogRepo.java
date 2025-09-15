package com.example.BLoggingApplication.repositery;

import com.example.BLoggingApplication.model.Post;
import org.springframework.data.jpa.repository.JpaRepository;

public interface BlogRepo extends JpaRepository<Post,Integer> {
}
