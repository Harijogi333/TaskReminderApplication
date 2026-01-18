package com.taskRemainder.dto;

import java.time.LocalDate;
import java.time.LocalDateTime;

public class TaskExecutionResponseDto {

    private long taskId;
    private boolean completed;
    private LocalDate executionDate;
    private LocalDateTime completedAt;
    private boolean remainderSent;



    public TaskExecutionResponseDto(long taskId, boolean completed, LocalDateTime completedAt, LocalDate executionDate) {
        this.taskId = taskId;
        this.completed = completed;
        this.executionDate = executionDate;
        this.completedAt = completedAt;
    }

    public TaskExecutionResponseDto() {
    }

    public long getTaskId() {
        return taskId;
    }

    public void setTaskId(long taskId) {
        this.taskId = taskId;
    }

    public boolean isCompleted() {
        return completed;
    }

    public void setCompleted(boolean completed) {
        this.completed = completed;
    }

    public LocalDate getExecutionDate() {
        return executionDate;
    }

    public void setExecutionDate(LocalDate executionDate) {
        this.executionDate = executionDate;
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
