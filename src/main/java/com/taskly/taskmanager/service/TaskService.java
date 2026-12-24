package com.taskly.taskmanager.service;

import java.util.List;
import java.util.Optional;

import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestParam;

import com.taskly.taskmanager.entity.Task;
import com.taskly.taskmanager.repository.TaskRepository;

import jakarta.transaction.Transactional;

@Service
@Transactional
public class TaskService {
    private final TaskRepository taskRepository;

    public TaskService(TaskRepository taskRepository){
        this.taskRepository = taskRepository;
    }

    public List<Task> getAllTasks(){
        return taskRepository.findAll();
    }

    public Optional<Task> getTaskById(Long id){
        return taskRepository.findById(id);
    }
    
    public Task createTask(Task task){
        return taskRepository.save(task);
    }

    public Optional<Task> updateTask(
        @PathVariable Long id, @RequestBody Task updatedTask){
            return taskRepository.findById(id)
            .map(task -> {
                task.setTitle(updatedTask.getTitle());
                task.setDescription(updatedTask.getDescription());
                task.setCompleted(updatedTask.getCompleted());
                return taskRepository.save(task);
            });
    }


    public boolean deleteTask(Long id){
        return taskRepository.findById(id)
        .map(task -> {
            taskRepository.delete(task);
            return true;
        })
        .orElse(false);
    }
    public List<Task> getTasksByCompletionStatus(boolean status){
        return taskRepository.findByCompleted(status);
    }

    public List<Task> searchTasksByTitle(@RequestParam String title){
        return taskRepository.findByTitleContainingIgnoreCase(title);
    }
}
