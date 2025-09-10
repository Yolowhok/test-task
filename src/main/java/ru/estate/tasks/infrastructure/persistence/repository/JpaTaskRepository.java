package ru.estate.tasks.infrastructure.persistence.repository;

import ru.estate.tasks.domain.models.Task;
import ru.estate.tasks.domain.repository.TaskRepository;
import ru.estate.tasks.infrastructure.persistence.entity.TaskEntity;
import ru.estate.tasks.infrastructure.persistence.repository.internal.TaskJpaRepository;
import ru.estate.tasks.infrastructure.persistence.mapper.TaskPersistenceMapper;
import org.springframework.stereotype.Component;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Component
public class JpaTaskRepository implements TaskRepository {

    private final TaskJpaRepository jpaRepository;

    public JpaTaskRepository(TaskJpaRepository jpaRepository) {
        this.jpaRepository = jpaRepository;
    }

    @Override
    public Task save(Task task) {
        TaskEntity saved = jpaRepository.save(TaskPersistenceMapper.toEntity(task));
        return TaskPersistenceMapper.toDomain(saved);
    }

    @Override
    public Optional<Task> findById(Long id) {
        return jpaRepository.findById(id).map(TaskPersistenceMapper::toDomain);
    }

    @Override
    public boolean existsById(Long id) {
        return jpaRepository.existsById(id);
    }

    @Override
    public void deleteById(Long id) {
        jpaRepository.deleteById(id);
    }

    @Override
    public List<Task> findByDueDateRangeAndCompleted(LocalDate start, LocalDate end, Boolean completed) {
        return jpaRepository.findByDueDateRangeAndCompleted(start, end, completed)
                .stream()
                .map(TaskPersistenceMapper::toDomain)
                .collect(Collectors.toList());
    }
}


