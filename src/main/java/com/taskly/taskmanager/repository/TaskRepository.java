package com.taskly.taskmanager.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.taskly.taskmanager.entity.Task;

@Repository
public interface TaskRepository extends JpaRepository<Task,Long> {


    List<Task> findByCompleted(boolean completed);

    List<Task> findByTitleContainingIgnoreCase(String title);
    
}
