package com.taskly.taskmanager.controller;
import java.util.List;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.taskly.taskmanager.entity.Task;
import com.taskly.taskmanager.service.TaskService;

@RestController
@RequestMapping("/api/v1/tasks")
public class TaskController {

    private TaskService taskService;
    //Constructor Injection
    //@Autowired
    public TaskController(TaskService taskService){
        this.taskService = taskService;
    }

    @GetMapping
    public List<Task> getAllTasks(){
        return taskService.getAllTasks();
    }
    @PostMapping
    
    public ResponseEntity<Task> createTask(@RequestBody Task task){
        Task savedTask =  taskService.createTask(task);
        return ResponseEntity.status(HttpStatus.CREATED).body(savedTask);
    }

    @GetMapping("/{id}")
    public ResponseEntity<Task> getTaskById(@PathVariable Long id){
        return taskService.getTaskById(id)
            .map(ResponseEntity::ok).
            orElse(ResponseEntity.notFound().build());
     
    }

    @PutMapping("/{id}")
    public ResponseEntity<Task> updateTask(
        @PathVariable Long id, @RequestBody Task updatedTask){
            return taskService.updateTask(id, updatedTask)  
            .map(ResponseEntity::ok)
            .orElse(ResponseEntity.notFound().build());
     
    }


    @DeleteMapping("{id}")
    public ResponseEntity<Void> deleteTask(@PathVariable Long id){
        return taskService.deleteTask(id) ?
        ResponseEntity.ok().build() :
        ResponseEntity.notFound().build();
    }
    
    @GetMapping("/completed/{status}")
    public List<Task> getTasksByCompletions(@PathVariable boolean status){
        return taskService.getTasksByCompletionStatus(status);
    }

    @GetMapping("/search")
    public List<Task> searchTasksByTitle(@RequestParam String title){
        return taskService.searchTasksByTitle(title);
    }
}
