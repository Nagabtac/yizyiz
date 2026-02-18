package com.legit.yizyiz.controller;

import com.legit.tasksapi.api.TasksApi;
import com.legit.tasksapi.model.Task;
import com.legit.tasksapi.model.TaskRequest;
import com.legit.yizyiz.service.TaskService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.RestController;
import java.util.List;
import java.util.stream.Collectors;

@RestController
public class TaskController implements TasksApi {

    private final TaskService taskService;

    public TaskController(TaskService taskService) {
        this.taskService = taskService;
    }

    @Override
    public ResponseEntity<Task> createTask(TaskRequest taskRequest) {
        var savedEntity = taskService.saveTask(taskRequest);
        return new ResponseEntity<>(mapToModel(savedEntity), HttpStatus.CREATED);
    }

    @Override
    public ResponseEntity<List<Task>> getTasks() {
        var tasks = taskService.getAllTasks().stream()
                .map(this::mapToModel)
                .collect(Collectors.toList());
        return ResponseEntity.ok(tasks);
    }

    private Task mapToModel(com.legit.yizyiz.entity.Task entity) {
        Task model = new Task();
        model.setId(entity.getId());
        model.setTitle(entity.getTitle());
        model.setDescription(entity.getDescription());
        model.setCompleted(entity.isCompleted());
        return model;
    }
}