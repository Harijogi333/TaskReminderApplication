package com.taskRemainder.dto;

import jakarta.validation.constraints.NotNull;

public class TaskExecuteRequest {

    @NotNull
    private long taskId;
    @NotNull
    private boolean completed;

    public TaskExecuteRequest() {
    }

    public TaskExecuteRequest(long taskId, boolean completed) {
        this.taskId = taskId;
        this.completed = completed;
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
}
