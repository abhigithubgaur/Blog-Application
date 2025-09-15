package com.example.BLoggingApplication.controller;

import com.example.BLoggingApplication.model.Post;
import com.example.BLoggingApplication.repositery.BlogRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
public class BlogController {

    @Autowired
    BlogRepo blogRepo;

    @GetMapping("/")
    public String viewHomePage(Model model){
         model.addAttribute("listPosts",blogRepo.findAll());
         return "index";
    }

    @GetMapping("/new")
    public String newPost(Model model){
        model.addAttribute("post", new Post());
        return "new_post";
    }

    @PostMapping("/save")
    public String savePost(@ModelAttribute Post post){
        blogRepo.save(post);
        return "redirect:/";
    }

    @GetMapping("/edit/{id}")
    public String editPost(@PathVariable int id, Model model){
        model.addAttribute("post",blogRepo.findById(id));
        return "edit_post";
    }

    @PostMapping("/update")
    public String updatePost(@ModelAttribute("post") Post post){
        blogRepo.save(post);
        return "redirect:/";
    }

    @GetMapping("/delete/{id}")
    public String deletePost(@PathVariable int id){
        blogRepo.deleteById(id);
        return "redirect:/";
    }
}
