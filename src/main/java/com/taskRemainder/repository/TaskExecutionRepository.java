package com.taskRemainder.repository;

import com.taskRemainder.model.TaskExecution;
import org.springframework.data.jpa.repository.JpaRepository;

import java.time.LocalDate;
import java.util.Optional;

public interface TaskExecutionRepository extends JpaRepository<TaskExecution,Long> {

    Optional<TaskExecution> findByTaskIdAndExecutionDate(Long taskId, LocalDate executionDate);
}
