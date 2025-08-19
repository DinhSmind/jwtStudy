package org.example.todo.repositories;

import org.example.todo.entity.task.TaskEntity;
import org.example.todo.entity.task.TaskSearchEntity;
import org.example.todo.properties.BaseAppProperties;
import org.example.todo.repositories.api.ApiClient;
import org.springframework.core.ParameterizedTypeReference;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public class TaskRepository extends BaseRepository {
    private final ApiClient apiClient;

    public TaskRepository(BaseAppProperties baseAppProperties) {
        super(baseAppProperties);
        this.apiClient = new ApiClient(baseAppProperties, "/api/tasks");
    }


    public List<TaskEntity> find(TaskSearchEntity entity, String bearerToken) {
        var builder = apiClient.builder("/search");
        builder.queryParam("summary", entity.summary());
        if (entity.status() != null && !entity.status().isEmpty()) {
            builder.queryParam("status", String.join(",", entity.status().stream().map(Enum::name).toList()));
        }
        if (entity.priority() != null && !entity.priority().isEmpty()) {
            builder.queryParam("priority", String.join(",", entity.priority().stream().map(Enum::name).toList()));
        }

        return apiClient.get(builder, new ParameterizedTypeReference<List<TaskEntity>>() {}, bearerToken);
    }

    public Optional<TaskEntity> findById(long taskId, String token) {
        var builder = apiClient.builder("/" + taskId);
        builder.queryParam("taskId", taskId);

        return Optional.ofNullable(apiClient.get(builder, TaskEntity.class, token));
    }

    public void create(TaskEntity entity, String token) {
        var builder = apiClient.builder("/create");

          apiClient.post(builder, entity, TaskEntity.class, token);
    }

    public void update(TaskEntity entity, String token) {
        var builder = apiClient.builder("/update");

         apiClient.put(builder, entity, TaskEntity.class, token);

    }

    public void delete(long id, String token) {
        var builder = apiClient.builder("/delete/" + id);

         apiClient.delete(builder, TaskEntity.class, token);
    }

    public void deleteBatch(List<Long> ids, String token) {
        var builder = apiClient.builder("/deleteBatch");

         apiClient.post(builder, ids, TaskEntity.class, token);
    }

}
