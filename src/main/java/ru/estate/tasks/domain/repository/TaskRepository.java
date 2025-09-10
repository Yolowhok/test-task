package ru.estate.tasks.domain.repository;

import ru.estate.tasks.domain.models.Task;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

public interface TaskRepository {
    Task save(Task task);
    Optional<Task> findById(Long id);
    boolean existsById(Long id);
    void deleteById(Long id);
    List<Task> findByDueDateRangeAndCompleted(LocalDate start, LocalDate end, Boolean completed);
}


