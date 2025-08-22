package com.projeto.todolist.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class PageController {

	@GetMapping("/index")
    public String index() {
        return "index";
    }
	
    @GetMapping("/add-task")
    public String addTaskPage() {
        return "paginas/add-task";
    }

    @GetMapping("/view-tasks")
    public String viewTasksPage() {
        return "paginas/view-task";
    }
}