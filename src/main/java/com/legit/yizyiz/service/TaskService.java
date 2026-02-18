package com.legit.yizyiz.service;

import com.legit.yizyiz.entity.Task;
import com.legit.tasksapi.model.TaskRequest;
import com.legit.yizyiz.repository.TaskRepository;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class TaskService {

    private final TaskRepository taskRepository;

    public TaskService(TaskRepository taskRepository) {
        this.taskRepository = taskRepository;
    }

    public Task saveTask(TaskRequest request) {
        Task entity = new Task();
        entity.setTitle(request.getTitle());
        entity.setDescription(request.getDescription());
        entity.setCompleted(request.getCompleted() != null && request.getCompleted());
        return taskRepository.save(entity);
    }

    public List<Task> getAllTasks() {
        return taskRepository.findAll();
    }
}