package ru.estate.tasks.application.usecase;

import ru.estate.tasks.domain.models.Task;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

public interface TaskUseCase {
    Task create(Task task);
    Optional<Task> getById(Long id);
    Optional<Task> update(Long id, Task task);
    boolean delete(Long id);
    Optional<Task> setCompleted(Long id, boolean completed);
    List<Task> listToday(Boolean completed);
    List<Task> listThisWeek(Boolean completed);
    List<Task> listThisMonth(Boolean completed);
    List<Task> listInRange(LocalDate start, LocalDate end, Boolean completed);
}


