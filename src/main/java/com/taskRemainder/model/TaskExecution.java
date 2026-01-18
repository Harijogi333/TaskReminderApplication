package com.taskRemainder.model;

import jakarta.persistence.*;
import org.hibernate.annotations.UpdateTimestamp;

import java.time.LocalDate;
import java.time.LocalDateTime;

@Entity
@Table(name = "task_execution",
        uniqueConstraints = {
                @UniqueConstraint(
                        name = "uk_task_execution_task_date",
                        columnNames = {"task_id", "execution_date"})
        }
)
public class TaskExecution {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "task_id", nullable = false)
    private Task task;

    @Column(name = "execution_date", nullable = false)
    private LocalDate executionDate;

    @Column(name="remainder_sent",nullable = false)
    private boolean remainderSent=false;

    @Column(name = "is_completed", nullable = false)
    private boolean completed=false;

    @Column(name = "completed_at")
    private LocalDateTime completedAt;

    public TaskExecution() {
    }

    public TaskExecution(Long id, Task task, LocalDate executionDate, boolean completed, LocalDateTime completedAt) {
        this.id = id;
        this.task = task;
        this.executionDate = executionDate;
        this.completed = completed;
        this.completedAt = completedAt;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public Task getTask() {
        return task;
    }

    public void setTask(Task task) {
        this.task = task;
    }

    public LocalDate getExecutionDate() {
        return executionDate;
    }

    public void setExecutionDate(LocalDate executionDate) {
        this.executionDate = executionDate;
    }

    public boolean isCompleted() {
        return completed;
    }

    public void setCompleted(boolean completed) {
        this.completed = completed;
    }

    public LocalDateTime getCompletedAt() {
        return completedAt;
    }

    public void setCompletedAt(LocalDateTime completedAt) {
        this.completedAt = completedAt;
    }

    public boolean isRemainderSent() {
        return remainderSent;
    }

    public void setRemainderSent(boolean remainderSent) {
        this.remainderSent = remainderSent;
    }
}

