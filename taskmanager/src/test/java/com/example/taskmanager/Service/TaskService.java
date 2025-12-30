package com.example.taskmanager.Service;

import java.util.List;

import com.example.taskmanager.Model.Task;
import com.example.taskmanager.Model.User;
import com.example.taskmanager.Repository.TaskRepository;

public class TaskService {
    
    private final TaskRepository taskRepository;
    private final UserService userService;

    public TaskService(TaskRepository taskRepository, UserService userService){
        this.taskRepository = taskRepository;
        this.userService = userService;
    }
  
    public Task createTask(Task task){
        return taskRepository.save(task);
    } 
    public Task getTaskById(Long id){
        return taskRepository.findById(id).orElseThrow(() -> new RuntimeException());
    }

    public Task assignTask(Long taskId, Long userId){
        Task task = taskRepository.findById(taskId).orElseThrow(() -> new RuntimeException("Task Not found"));

        User user = userService.getUser(userId);
        task.setAssignedUser(null);

        return taskRepository.save(task);
    }
}
