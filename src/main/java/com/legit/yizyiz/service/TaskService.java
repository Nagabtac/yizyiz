package com.legit.yizyiz.service;

import com.legit.yizyiz.entity.Task;
import com.legit.tasksapi.model.TaskRequest;
import com.legit.yizyiz.repository.TaskRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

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


    public Optional<Task> getTaskById(Long id) {
        return taskRepository.findById(id);
    }


    public boolean deleteTask(Long id) {
        if (taskRepository.existsById(id)) {
            taskRepository.deleteById(id);
            return true;
        }
        return false;
    }

public Optional<Task> updateTask(Long id, TaskRequest request) {
    return taskRepository.findById(id).map(task -> {
        task.setTitle(request.getTitle());
        task.setDescription(request.getDescription());
        task.setCompleted(request.getCompleted() != null && request.getCompleted());
        return taskRepository.save(task);
    });
}

}
