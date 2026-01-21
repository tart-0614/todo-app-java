package com.example.demo.controller;

import java.time.LocalDate;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;

import com.example.demo.entity.Todo;
import com.example.demo.repository.TodoRepository;

@Controller
public class TodoController {

    @Autowired
    private TodoRepository repository;

    @GetMapping("/")
    public String index(Model model) {
        List<Todo> todos = repository.findAll();
        model.addAttribute("todos", todos);
        return "index";
    }

    @GetMapping("/sort/deadline")
    public String sortByDeadline(Model model) {
        List<Todo> todos = repository.findAllByOrderByDeadlineAsc();
        model.addAttribute("todos", todos);
        return "index";
    }

    @GetMapping("/today")
    public String showTodayTasks(Model model) {
        List<Todo> todos = repository.findAllByDeadline(LocalDate.now());
        model.addAttribute("todos", todos);
        return "index";
    }

    @GetMapping("/add")
    public String addForm(Model model) {
        model.addAttribute("todo", new Todo());
        return "add";
    }

    @PostMapping("/add")
    public String save(@ModelAttribute Todo todo) {
        todo.setCreatedAt(LocalDate.now());
        repository.save(todo);
        return "redirect:/";
    }
}