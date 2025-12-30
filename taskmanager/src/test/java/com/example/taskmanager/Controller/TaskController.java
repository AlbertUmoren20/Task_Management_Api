package com.example.taskmanager.Controller;

import java.util.List;

import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.taskmanager.Model.Task;
import com.example.taskmanager.Service.TaskService;


@RestController
@RequestMapping("/api/tasks")
public class TaskController {
    private final TaskService taskService;

    public TaskController(TaskService taskService){
        this.taskService = taskService;
    }

    @PostMapping
    public Task createTask(@RequestBody Task task){
        return taskService.createTask(task);
        }

    public Task assignTask(
        @PathVariable Long taskId, 
        @PathVariable Long userId){
            return taskService.assignTask(taskId, userId);  
    }

    public Task getUserTasks(@PathVariable Long userId){
        return taskService.getTaskById(userId);
    }
}
