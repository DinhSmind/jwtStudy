package org.example.todo.controllers;

import lombok.RequiredArgsConstructor;
import org.example.todo.entity.task.TaskEntity;
import org.example.todo.entity.task.TaskPriority;
import org.example.todo.entity.task.TaskSearchEntity;
import org.example.todo.entity.task.TaskStatus;
import org.example.todo.services.TaskService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/tasks")
@RequiredArgsConstructor
public class TaskController {

    private final TaskService taskService;

    /**
     * タスクを検索するエンドポイント。
     * 検索条件に一致するタスクのリストを返します。
     *
     * @param summary タスクの概要（オプション）
     * @param status  タスクの状態（オプション）
     * @param priority タスクの優先度（オプション）
     * @return 検索条件に一致するタスクリスト
     */

    @GetMapping("/search")
    public List<TaskEntity> searchTasks(@RequestParam(required = false) String summary,
                                        @RequestParam(required = false) List<TaskStatus> status,
                                        @RequestParam(required = false) List<TaskPriority> priority) {

        TaskSearchEntity taskEntity = new TaskSearchEntity(summary, status, priority);
        return taskService.find(taskEntity);
    }

    @GetMapping("/list")
    public List<TaskEntity> getAllTasks() {
        return taskService.getlist();
    }

    @GetMapping("/{TaskId}")
    public TaskEntity getTaskById(@RequestParam long taskId) {
        return taskService.findById(taskId)
                .orElseThrow(() -> new RuntimeException("Task not found with id: " + taskId));
    }

    @PostMapping("/create")
    public void createTask(@RequestBody TaskEntity taskEntity) {
        taskService.create(taskEntity);
    }

    @PutMapping("/update")
    public void updateTask(@RequestBody TaskEntity taskEntity) {
        taskService.update(taskEntity);
    }

    @DeleteMapping("/delete/{taskId}")
    public void deleteTask(@PathVariable long taskId) {
        taskService.delete(taskId);
    }

}
