package ru.estate.tasks.interfaces.rest.controller;

import ru.estate.tasks.application.usecase.TaskUseCase;
import ru.estate.tasks.domain.models.Task;
import ru.estate.tasks.interfaces.rest.request.TaskRequest;
import ru.estate.tasks.interfaces.rest.response.TaskResponse;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.net.URI;
import java.time.LocalDate;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/api/tasks")
public class TaskController {

    private final TaskUseCase service;

    public TaskController(TaskUseCase service) {
        this.service = service;
    }

    @GetMapping("/today")
    public List<TaskResponse> listToday(@RequestParam(value = "completed", required = false) Boolean completed) {
        return service.listToday(completed).stream().map(this::toResponse).collect(Collectors.toList());
    }

    @GetMapping("/week")
    public List<TaskResponse> listWeek(@RequestParam(value = "completed", required = false) Boolean completed) {
        return service.listThisWeek(completed).stream().map(this::toResponse).collect(Collectors.toList());
    }

    @GetMapping("/month")
    public List<TaskResponse> listMonth(@RequestParam(value = "completed", required = false) Boolean completed) {
        return service.listThisMonth(completed).stream().map(this::toResponse).collect(Collectors.toList());
    }

    @GetMapping
    public List<TaskResponse> listRange(@RequestParam("start") LocalDate start,
                                   @RequestParam("end") LocalDate end,
                                   @RequestParam(value = "completed", required = false) Boolean completed) {
        return service.listInRange(start, end, completed).stream().map(this::toResponse).collect(Collectors.toList());
    }

    @GetMapping("/{id}")
    public ResponseEntity<TaskResponse> getById(@PathVariable Long id) {
        Optional<Task> task = service.getById(id);
        return task.map(value -> ResponseEntity.ok(toResponse(value)))
                .orElseGet(() -> ResponseEntity.notFound().build());
    }

    @PostMapping
    public ResponseEntity<TaskResponse> create(@Valid @RequestBody TaskRequest request) {
        Task created = service.create(toDomain(request));
        TaskResponse result = toResponse(created);
        return ResponseEntity.created(URI.create("/api/tasks/" + result.getId())).body(result);
    }

    @PutMapping("/{id}")
    public ResponseEntity<TaskResponse> update(@PathVariable Long id, @Valid @RequestBody TaskRequest request) {
        Optional<Task> updated = service.update(id, toDomain(request));
        return updated.map(task -> ResponseEntity.ok(toResponse(task)))
                .orElseGet(() -> ResponseEntity.notFound().build());
    }

    @PatchMapping("/{id}/completed")
    public ResponseEntity<TaskResponse> setCompleted(@PathVariable Long id, @RequestParam("value") boolean value) {
        Optional<Task> updated = service.setCompleted(id, value);
        return updated.map(task -> ResponseEntity.ok(toResponse(task)))
                .orElseGet(() -> ResponseEntity.status(HttpStatus.NOT_FOUND).build());
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        boolean deleted = service.delete(id);
        return deleted ? ResponseEntity.noContent().build() : ResponseEntity.notFound().build();
    }

    private TaskResponse toResponse(Task task) {
        TaskResponse dto = new TaskResponse();
        dto.setId(task.getId());
        dto.setTitle(task.getTitle());
        dto.setDescription(task.getDescription());
        dto.setDueDate(task.getDueDate());
        dto.setCompleted(task.isCompleted());
        return dto;
    }

    private Task toDomain(TaskRequest dto) {
        Task task = new Task();
        task.setId(dto.getId());
        task.setTitle(dto.getTitle());
        task.setDescription(dto.getDescription());
        task.setDueDate(dto.getDueDate());
        task.setCompleted(Boolean.TRUE.equals(dto.getCompleted()));
        return task;
    }
}


