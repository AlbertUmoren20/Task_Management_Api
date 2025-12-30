package com.example.taskmanager.Repository;


import org.springframework.data.jpa.repository.JpaRepository;

import com.example.taskmanager.Model.User;

public interface UserRepository extends JpaRepository<User, Long>{
    
}
