package dev.techfujidev.spring.taskmanager.controller;

import dev.techfujidev.spring.taskmanager.model.Task;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.ArrayList;
import java.util.List;

@RestController
@RequestMapping("/tasks")
public class TaskController {


    @GetMapping
    public List<Task> getAllTasks() {
        var task = new Task(1L, "Task 1", "Description for Task 1", false);
        var task2 = new Task(2L, "Task 2", "Description for Task 2", false);
        var listaTask = new ArrayList<Task>();

        listaTask.add(task);
        listaTask.add(task2);
        return listaTask;
    }

}
