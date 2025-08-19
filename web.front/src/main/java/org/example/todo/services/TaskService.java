package org.example.todo.services;

import org.example.todo.entity.task.TaskEntity;
import org.example.todo.entity.task.TaskSearchEntity;
import org.example.todo.repositories.TaskRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class TaskService {
    private final TaskRepository taskRepository;

    public TaskService(TaskRepository taskRepository) {
        this.taskRepository = taskRepository;
    }


    public List<TaskEntity> find(TaskSearchEntity entity, String token) {
            return taskRepository.find(entity, token);
    }

    public Optional<TaskEntity> findById(long taskId, String token) {
        return taskRepository.findById(taskId , token);
    }

    public void create(TaskEntity entity, String token) {
        taskRepository.create(entity, token);
    }

    public void update(TaskEntity entity, String token) {
        taskRepository.update(entity, token);
    }

    public void delete(long id, String token) {
        taskRepository.delete(id, token);
    }

    public void deleteBatch(List<Long> ids, String token) {
            taskRepository.deleteBatch(ids, token);
    }
}
