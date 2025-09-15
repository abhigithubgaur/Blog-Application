package com.example.BLoggingApplication.model;

import jakarta.persistence.*;
import lombok.Data;

@Data
@Entity
@Table(name="BloggingApp")
public class Post {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;
    @Column(name = "Columns")
    private String title;
    @Column(name="Content")
    private String content;
    @Column(name="Author")
    private String author;

    public Post() {
    }

    public Post(int id, String title, String content, String author) {
        this.id = id;
        this.title = title;
        this.content = content;
        this.author = author;
    }
}
