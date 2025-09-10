package ru.estate.tasks.infrastructure.persistence.repository.internal;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import ru.estate.tasks.infrastructure.persistence.entity.TaskEntity;

import java.time.LocalDate;
import java.util.List;

public interface TaskJpaRepository extends JpaRepository<TaskEntity, Long> {

    @Query("select t from TaskEntity t where t.dueDate between :start and :end and (:completed is null or t.completed = :completed)")
    List<TaskEntity> findByDueDateRangeAndCompleted(@Param("start") LocalDate start,
                                                    @Param("end") LocalDate end,
                                                    @Param("completed") Boolean completed);
}


