package com.example.taskmanager.Repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.taskmanager.Model.Task;

public interface TaskRepository extends JpaRepository<Task, Long>{
     List<Task> findByAssignedUserId(Long id);
}
