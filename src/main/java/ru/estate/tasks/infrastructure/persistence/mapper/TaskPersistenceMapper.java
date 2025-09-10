package ru.estate.tasks.infrastructure.persistence.mapper;

import ru.estate.tasks.domain.models.Task;
import ru.estate.tasks.infrastructure.persistence.entity.TaskEntity;

public final class TaskPersistenceMapper {
    private TaskPersistenceMapper() {}

    public static Task toDomain(TaskEntity entity) {
        if (entity == null) return null;
        Task task = new Task();
        task.setId(entity.getId());
        task.setTitle(entity.getTitle());
        task.setDescription(entity.getDescription());
        task.setDueDate(entity.getDueDate());
        task.setCompleted(entity.isCompleted());
        return task;
    }

    public static TaskEntity toEntity(Task domain) {
        if (domain == null) return null;
        TaskEntity entity = new TaskEntity();
        entity.setId(domain.getId());
        entity.setTitle(domain.getTitle());
        entity.setDescription(domain.getDescription());
        entity.setDueDate(domain.getDueDate());
        entity.setCompleted(domain.isCompleted());
        return entity;
    }
}


