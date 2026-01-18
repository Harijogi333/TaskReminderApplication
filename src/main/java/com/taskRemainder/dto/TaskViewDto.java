package com.taskRemainder.dto;

import com.fasterxml.jackson.annotation.JsonInclude;

import java.time.LocalDateTime;
import java.time.LocalTime;

@JsonInclude(JsonInclude.Include.NON_NULL)
public class TaskViewDto {

    private String name;
    private String description;
    private long userId;
    private LocalTime executionTime;
    private Boolean completed;
    private LocalDateTime completedDate;
    private Boolean reminderSent;

    public TaskViewDto() {

    }

    public TaskViewDto(String name, String description,long userId,LocalTime executionTime, Boolean completed, LocalDateTime completedDate, Boolean reminderSent) {
        this.name = name;
        this.description=description;
        this.userId=userId;
        this.executionTime = executionTime;
        this.completed = completed;
        this.completedDate = completedDate;
        this.reminderSent = reminderSent;
    }

    public Boolean getReminderSent() {
        return reminderSent;
    }

    public void setReminderSent(Boolean reminderSent) {
        this.reminderSent = reminderSent;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public long getUserId() {
        return userId;
    }

    public void setUserId(long userId) {
        this.userId = userId;
    }

    public LocalDateTime getCompletedDate() {
        return completedDate;
    }

    public void setCompletedDate(LocalDateTime completedDate) {
        this.completedDate = completedDate;
    }

    public Boolean getCompleted() {
        return completed;
    }

    public void setCompleted(Boolean completed) {
        this.completed = completed;
    }

    public LocalTime getExecutionTime() {
        return executionTime;
    }

    public void setExecutionTime(LocalTime executionTime) {
        this.executionTime = executionTime;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }
}
