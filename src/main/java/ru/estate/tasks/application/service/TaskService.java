package ru.estate.tasks.application.service;

import ru.estate.tasks.application.usecase.TaskUseCase;
import ru.estate.tasks.domain.models.Task;
import ru.estate.tasks.domain.repository.TaskRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDate;
import java.time.temporal.TemporalAdjusters;
import java.util.List;
import java.util.Optional;

@Service
@Transactional
public class TaskService implements TaskUseCase {
    private final TaskRepository repository;

    public TaskService(TaskRepository repository) {
        this.repository = repository;
    }

    @Override
    public Task create(Task task) {
        task.setId(null);
        return repository.save(task);
    }

    @Override
    @Transactional(readOnly = true)
    public Optional<Task> getById(Long id) {
        return repository.findById(id);
    }

    @Override
    public Optional<Task> update(Long id, Task task) {
        return repository.findById(id).map(existing -> {
            existing.setTitle(task.getTitle());
            existing.setDescription(task.getDescription());
            existing.setDueDate(task.getDueDate());
            existing.setCompleted(task.isCompleted());
            return repository.save(existing);
        });
    }

    @Override
    public boolean delete(Long id) {
        if (!repository.existsById(id)) return false;
        repository.deleteById(id);
        return true;
    }

    @Override
    public Optional<Task> setCompleted(Long id, boolean completed) {
        return repository.findById(id).map(task -> {
            task.setCompleted(completed);
            return repository.save(task);
        });
    }

    @Override
    @Transactional(readOnly = true)
    public List<Task> listToday(Boolean completed) {
        LocalDate today = LocalDate.now();
        return listInRange(today, today, completed);
    }

    @Override
    @Transactional(readOnly = true)
    public List<Task> listThisWeek(Boolean completed) {
        LocalDate today = LocalDate.now();
        LocalDate start = today.with(java.time.DayOfWeek.MONDAY);
        LocalDate end = today.with(java.time.DayOfWeek.SUNDAY);
        return listInRange(start, end, completed);
    }

    @Override
    @Transactional(readOnly = true)
    public List<Task> listThisMonth(Boolean completed) {
        LocalDate today = LocalDate.now();
        LocalDate start = today.with(TemporalAdjusters.firstDayOfMonth());
        LocalDate end = today.with(TemporalAdjusters.lastDayOfMonth());
        return listInRange(start, end, completed);
    }

    @Override
    @Transactional(readOnly = true)
    public List<Task> listInRange(LocalDate start, LocalDate end, Boolean completed) {
        return repository.findByDueDateRangeAndCompleted(start, end, completed);
    }
}


