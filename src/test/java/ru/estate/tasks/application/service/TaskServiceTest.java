package ru.estate.tasks.application.service;

import ru.estate.tasks.domain.models.Task;
import ru.estate.tasks.infrastructure.persistence.entity.TaskEntity;
import ru.estate.tasks.infrastructure.persistence.repository.internal.TaskJpaRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.ArgumentCaptor;

import java.time.LocalDate;
import java.util.Optional;

import static org.assertj.core.api.Assertions.assertThat;
import static org.mockito.Mockito.*;

public class TaskServiceTest {

    private TaskJpaRepository repository;
    private TaskService service;

    @BeforeEach
    void setUp() {
        repository = mock(TaskJpaRepository.class);
        service = new TaskService(new ru.estate.tasks.infrastructure.persistence.repository.JpaTaskRepository(repository));
    }

    @Test
    void create_shouldPersistAndReturnDomain() {
        Task toCreate = new Task("Title", "Desc", LocalDate.now());
        TaskEntity saved = new TaskEntity();
        saved.setId(1L);
        saved.setTitle("Title");
        saved.setDescription("Desc");
        saved.setDueDate(LocalDate.now());
        saved.setCompleted(false);

        when(repository.save(any())).thenReturn(saved);

        Task result = service.create(toCreate);
        assertThat(result.getId()).isEqualTo(1L);

        ArgumentCaptor<TaskEntity> captor = ArgumentCaptor.forClass(TaskEntity.class);
        verify(repository).save(captor.capture());
        assertThat(captor.getValue().getId()).isNull();
    }

    @Test
    void setCompleted_shouldUpdateFlag() {
        TaskEntity existing = new TaskEntity();
        existing.setId(10L);
        existing.setTitle("T");
        when(repository.findById(10L)).thenReturn(Optional.of(existing));
        when(repository.save(any())).thenAnswer(inv -> inv.getArgument(0));

        Optional<Task> updated = service.setCompleted(10L, true);
        assertThat(updated).isPresent();
        assertThat(updated.get().isCompleted()).isTrue();
    }
}


